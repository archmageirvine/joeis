package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297200 Number of label-increasing forests with branching bounded by 4.
 * @author Gregory Morse
 */
public class A297200 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297200() {
    super(4, 1);
  }
}
