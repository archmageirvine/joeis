package irvine.oeis.a274;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274413 Decimal expansion of V_2A, a Quantum Field Theory constant related to the coloring of the tetrahedron with two masses (adjacent case).
 * @author Gregory Morse
 */
public class A274413 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A274413() {
    super(1, Zeta.zeta(3).multiply(6).subtract(Zeta.zeta(4).multiply(5)));
  }
}
