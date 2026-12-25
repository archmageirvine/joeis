package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.transform.MixedRadixEmirps;

/**
 * A333425 Primorial base emirps: prime numbers whose primorial base reversal is a different prime.
 * @author Gregory Morse
 */
public class A333425 extends MixedRadixEmirps {

  /** Construct the sequence. */
  public A333425() {
    super(k -> Functions.PRIME.i(k + 1));
  }
}
