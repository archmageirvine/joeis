package irvine.oeis.a401;

import irvine.math.cr.CR;
import irvine.oeis.a244.A244996;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A401028 Decimal expansion of 5*Pi^2/(36*Cl_2(Pi/3)), where Cl_2(x) = - Integral_{u=0..x} log(2*sin(u/2)) du.
 * @author Gregory Morse
 */
public class A401028 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A401028() {
    super(1, CR.PI.multiply(5).divide(new A244996().getCR().multiply(36)));
  }
}
