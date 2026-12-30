package irvine.oeis.a242;

import irvine.math.cr.CR;
import irvine.oeis.a096.A096418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A242711 Decimal expansion of C_3, a constant related to sharp inequalities for the product of 3 polynomials, which was introduced by David Boyd.
 * @author Gregory Morse
 */
public class A242711 extends DecimalExpansionSequence {

  protected A242711(final int m) {
    super(1, A096418.clausen(CR.PI.multiply(m - 1).divide(m)).multiply(m).divide(CR.PI).exp());
  }

  /** Construct the sequence. */
  public A242711() {
    this(3);
  }
}
