package irvine.oeis.a333;

import irvine.oeis.transform.MixedRadixEmirps;

/**
 * A333422 Factorial base emirps: prime numbers whose factorial base reversal is a different prime.
 * @author Gregory Morse
 */
public class A333422 extends MixedRadixEmirps {

  /** Construct the sequence. */
  public A333422() {
    super(k -> k + 2);
  }
}
