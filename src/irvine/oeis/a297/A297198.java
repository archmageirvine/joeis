package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297198 Related to label-increasing forests with branching bounded by 3.
 * @author Gregory Morse
 */
public class A297198 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297198() {
    super(3, 3);
  }
}
