package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297197 Related to label-increasing forests with branching bounded by 3.
 * @author Gregory Morse
 */
public class A297197 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297197() {
    super(3, 2);
  }
}
