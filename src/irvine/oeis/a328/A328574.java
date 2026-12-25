package irvine.oeis.a328;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A328574 a(1) = 0, and, for n &gt;= 2, numbers n whose primorial base expansion doesn't contain any nonleading zeros.
 * @author Gregory Morse
 */
public class A328574 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A328574() {
    super(1, true, false, (k, max) -> max, d -> d != 0);
  }
}
