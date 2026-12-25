package irvine.oeis.a328;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A328770 Numbers in whose primorial base expansion any digit is at most half of the maximal allowed digit for that position.
 * @author Gregory Morse
 */
public class A328770 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A328770() {
    super(1, true, false, (k, max) -> max / 2, d -> true);
  }
}
