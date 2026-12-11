package irvine.oeis.a339;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339846 Number of even-length factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A339846 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A339846() {
    super(n -> true, false, k -> (k & 1) == 0);
  }
}
