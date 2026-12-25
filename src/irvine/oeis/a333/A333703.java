package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.transform.MixedRadixPrefixDivisibility;

/**
 * A333703 Numbers k such that k divides the sum of digits in primorial base of all numbers from 1 to k.
 * @author Gregory Morse
 */
public class A333703 extends MixedRadixPrefixDivisibility {

  /** Construct the sequence. */
  public A333703() {
    super(k -> Functions.PRIME.i(k + 1));
  }
}
