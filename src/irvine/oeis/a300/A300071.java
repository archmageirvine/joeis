package irvine.oeis.a300;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A300071 Decimal expansion of the member z of a triple (x, y, z) solving a certain historical system of three equations with positive y.
 * @author Gregory Morse
 */
public class A300071 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A300071() {
    super(1, CR.PHI.subtract(CR.PHI.subtract(1).multiply(CR.PHI.sqrt())).multiply(5));
  }
}
