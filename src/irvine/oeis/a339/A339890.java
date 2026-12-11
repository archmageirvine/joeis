package irvine.oeis.a339;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339890 Number of odd-length factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A339890 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A339890() {
    super(n -> true, false, k -> (k & 1) != 0);
  }
}
