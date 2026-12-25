package irvine.oeis.a363;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A363242 Numbers whose primorial-base representation contains only odd digits.
 * @author Gregory Morse
 */
public class A363242 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A363242() {
    super(1, false, false, (k, max) -> max, d -> (d & 1) != 0);
  }
}
