package irvine.oeis.a115;

import irvine.oeis.base.PandigitalPairs;

/**
 * A115929 Numbers k such that k and 4*k, taken together, are zeroless pandigital, that is, use all the digits 1-9 exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115929 extends PandigitalPairs {

  /** Construct the sequence. */
  public A115929() {
    super(4, true);
  }
}
