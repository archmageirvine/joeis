package irvine.oeis.a297;

import irvine.oeis.recur.BoundedIncreasingForest;

/**
 * A297203 Related to label-increasing forests with branching bounded by 4.
 * @author Gregory Morse
 */
public class A297203 extends BoundedIncreasingForest {

  /** Construct the sequence. */
  public A297203() {
    super(4, 4);
  }
}
