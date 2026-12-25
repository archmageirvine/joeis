package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297201 Related to label-increasing forests with branching bounded by 4.
 * @author Gregory Morse
 */
public class A297201 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297201() {
    super(4, 2);
  }
}
