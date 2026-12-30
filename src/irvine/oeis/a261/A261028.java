package irvine.oeis.a261;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A261028 Decimal expansion of Cl_2(5*Pi/6), where Cl_2 is the Clausen function of order 2.
 * @author Gregory Morse
 */
public class A261028 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A261028() {
    super(0, A261026.CATALAN.multiply(2).divide(3).subtract(A261026.QUARTER));
  }
}
