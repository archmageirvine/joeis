package irvine.oeis.a100;

import irvine.oeis.a006.A006519;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A100338 Decimal expansion of the constant x whose continued fraction expansion equals A006519 (highest power of 2 dividing n).
 * @author Gregory Morse
 */
public class A100338 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A100338() {
    super(1, new A006519());
  }
}
