package irvine.oeis.a100;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A100941 Decimal expansion of the nested surd sqrt(Pi + sqrt(Pi + sqrt(Pi + ...))).
 * @author Gregory Morse
 */
public class A100941 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A100941() {
    super(CR.PI.multiply(4).add(CR.ONE).sqrt().add(CR.ONE).shiftRight(1));
  }
}
