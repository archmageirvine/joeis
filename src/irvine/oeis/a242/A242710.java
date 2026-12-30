package irvine.oeis.a242;

import irvine.oeis.a244.A244996;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A242710 Decimal expansion of "beta", a Kneser-Mahler polynomial constant (a constant related to the asymptotic evaluation of the supremum norm of polynomials).
 * @author Gregory Morse
 */
public class A242710 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A242710() {
    super(1, new A244996().getCR().exp());
  }
}
