package irvine.oeis.a274;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274414 Decimal expansion of V_2N, a Quantum Field Theory constant related to the coloring of the tetrahedron with two masses (non-adjacent case).
 * @author Gregory Morse
 */
public class A274414 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A274414() {
    super(1, Zeta.zeta(3).multiply(6)
      .subtract(Zeta.zeta(4).multiply(21).divide(2))
      .subtract(CR.PI.square().multiply(2).divide(3).multiply(CR.LOG2.square()))
      .add(CR.TWO.divide(3).multiply(CR.LOG2.pow(4)))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(16)));
  }
}
