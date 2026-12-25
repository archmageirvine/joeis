package irvine.oeis.a370;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A370133 Numbers with no digit larger than 3 in primorial base, A049345.
 * @author Gregory Morse
 */
public class A370133 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A370133() {
    super(1, true, false, (k, max) -> Math.min(3, max), d -> true);
  }
}
