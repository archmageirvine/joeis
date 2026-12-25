package irvine.oeis.a370;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A370132 Numbers with no digit larger than 2 in primorial base, A049345.
 * @author Gregory Morse
 */
public class A370132 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A370132() {
    super(1, true, false, (k, max) -> Math.min(2, max), d -> true);
  }
}
