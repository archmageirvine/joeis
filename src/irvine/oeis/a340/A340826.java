package irvine.oeis.a340;

import irvine.math.cr.CR;
import irvine.oeis.a096.A096418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A340826 Decimal expansion of Cl_2(Pi/5), where Cl_2 is the Clausen function of order 2.
 * @author Gregory Morse
 */
public class A340826 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A340826() {
    super(0, A096418.clausen(CR.PI.divide(5)));
  }
}
