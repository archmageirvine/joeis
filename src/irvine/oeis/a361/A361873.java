package irvine.oeis.a361;

import irvine.oeis.a016.A016777;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A361873 Decimal representation of continued fraction 1, 4, 7, 10, 13, 16, 19, ... (A016777).
 * @author Gregory Morse
 */
public class A361873 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A361873() {
    super(1, new A016777());
  }
}
