package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A377805 Decimal expansion of the volume of a snub dodecahedron with unit edge length.
 * @author Gregory Morse
 */
public class A377805 extends DecimalExpansionSequence {

  private static CR volume() {
    final CR x = new A377849().getCR();
    return CR.PHI.multiply(3).add(1).multiply(x).multiply(x.add(1)).subtract(CR.PHI.divide(6)).subtract(2)
      .divide(x.square().multiply(3).subtract(CR.PHI.square()).sqrt());
  }

  /** Construct the sequence. */
  public A377805() {
    super(2, volume());
  }
}
