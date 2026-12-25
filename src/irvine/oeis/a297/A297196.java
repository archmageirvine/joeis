package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297196 Number of label-increasing forests with branching bounded by 3.
 * @author Gregory Morse
 */
public class A297196 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297196() {
    super(3, 1);
  }
}
