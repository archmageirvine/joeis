package irvine.oeis.a261;

import irvine.math.cr.CR;
import irvine.oeis.a096.A096418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A261025 Decimal expansion of Cl_2(Pi/4), where Cl_2 is the Clausen function of order 2.
 * @author Gregory Morse
 */
public class A261025 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A261025() {
    super(0, A096418.clausen(CR.PI.divide(4)));
  }
}
