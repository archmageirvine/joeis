package irvine.oeis.a328;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A328849 Numbers in whose primorial base expansion only even digits appear.
 * @author Gregory Morse
 */
public class A328849 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A328849() {
    super(1, true, false, (k, max) -> max, d -> (d & 1) == 0);
  }
}
