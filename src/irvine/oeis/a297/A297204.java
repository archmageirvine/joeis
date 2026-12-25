package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297204 Number of label-increasing forests with branching bounded by 5.
 * @author Gregory Morse
 */
public class A297204 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297204() {
    super(5, 1);
  }
}
