# Argus: Network Intrusion Detector

A machine learning model that classifies a network connection as **normal** or **attack**.

## Dataset

[NSL-KDD](https://www.kaggle.com/datasets/hassan06/nslkdd)

| File | Connections | Used for |
|---|---|---|
| `KDDTrain+.txt` | 125,973 | Training and validation |
| `KDDTest+.txt` | 22,544 | Final testing |

The test set contains **17 attack types that never appear in training**.

## Method

1. Turned every label into a binary target: `0` for normal, `1` for attack.
2. Removed `label` and `difficulty` from the inputs to avoid data leakage.
3. One-hot encoded `protocol_type`, `service` and `flag`, giving 122 features.
4. Trained a Random Forest (`random_state=42`) on 80% of the training data.
5. Chose the decision threshold (0.1) on the remaining 20%, keeping validation false alarms under 1%.

## Results

On the test set, at a threshold of 0.1:

| Metric | Value |
|---|---|
| Accuracy | 87.7% |
| Missed attacks | 14.1% (1,809) |
| False alarms | 9.8% (953) |

| | Predicted normal | Predicted attack |
|---|---|---|
| **Actually normal** | 8,758 | 953 |
| **Actually attack** | 1,809 | 11,024 |

A first baseline (trained on all the training data, threshold 0.5) reached 76.5% accuracy and missed 39.2% of attacks, with 2.7% false alarms.

## Limitations

- **Rare attacks:** `guess_passwd` and `warezmaster` make up more than half of the missed attacks. They had only 53 and 20 training examples, which is the likely reason.
- **New attacks:** about 44% of the missed attacks are types the model never saw in training.
- **Validation is optimistic:** at the same threshold, false alarms were 0.81% on validation but 9.8% on test.
- **Old data:** NSL-KDD is a benchmark derived from 1999 traffic, so these results don't show how the model would perform on a modern network.

## How to Run

1. Create a Kaggle notebook and import the `.ipynb` file from this repository.
2. Upload `KDDTrain+.txt` and `KDDTest+.txt` as a dataset.
3. Update the two file paths in the loading cell.
4. Select **Run All**.

---

*My function is to build and achieve*
