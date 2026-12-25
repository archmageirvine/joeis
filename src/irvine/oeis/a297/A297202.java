package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297202 Related to label-increasing forests with branching bounded by 4.
 * @author Gregory Morse
 */
public class A297202 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297202() {
    super(4, 3);
  }
}
