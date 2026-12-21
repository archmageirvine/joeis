package irvine.oeis.a274;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274412 Decimal expansion of V_1, a Quantum Field Theory constant related to the coloring of the tetrahedron with one mass.
 * @author Gregory Morse
 */
public class A274412 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A274412() {
    super(2, Zeta.zeta(3).multiply(6).add(Zeta.zeta(4).multiply(3)));
  }
}
