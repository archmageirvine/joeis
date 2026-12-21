package irvine.oeis.a300;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A300073 Decimal expansion of the member z of a triple (x, y, z) satisfying a certain historical system of three equations with negative y.
 * @author Gregory Morse
 */
public class A300073 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A300073() {
    super(2, CR.PHI.add(CR.PHI.subtract(1).multiply(CR.PHI.sqrt())).multiply(5));
  }
}
