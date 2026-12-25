package irvine.oeis.a373;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.recur.KSumUlam;

/**
 * A373056 Numbers k that divide the k-th Ulam number.
 * @author Gregory Morse
 */
public class A373056 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A373056() {
    super(1, 1, new KSumUlam(2), DIVISIBLE_BY_INDEX);
  }
}
