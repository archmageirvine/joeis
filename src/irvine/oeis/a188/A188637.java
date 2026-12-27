package irvine.oeis.a188;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A188637 Continued fraction for length/width of a meta-silver rectangle.
 * @author Gregory Morse
 */
public class A188637 extends CertifiedContinuedFractionSequence {

  private static final CR SILVER = CR.ONE.add(CR.SQRT2);

  /** Construct the sequence. */
  public A188637() {
    super(0, SILVER.add(SILVER.square().add(4).sqrt()).shiftRight(1));
  }
}
