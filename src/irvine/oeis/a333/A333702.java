package irvine.oeis.a333;

import irvine.oeis.transform.MixedRadixPrefixDivisibility;

/**
 * A333702 Numbers k such that k divides the sum of digits in factorial base of all numbers from 1 to k.
 * @author Gregory Morse
 */
public class A333702 extends MixedRadixPrefixDivisibility {

  /** Construct the sequence. */
  public A333702() {
    super(k -> k + 2);
  }
}
