package irvine.oeis.a328;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A328840 Numbers with no digit 1 in their primorial base expansion (A049345).
 * @author Gregory Morse
 */
public class A328840 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A328840() {
    super(1, true, false, (k, max) -> max, d -> d != 1);
  }
}
