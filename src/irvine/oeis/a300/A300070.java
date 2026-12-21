package irvine.oeis.a300;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A300070 Decimal expansion of the positive member y of a triple (x, y, z) solving a certain historical system of three equations.
 * @author Gregory Morse
 */
public class A300070 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A300070() {
    super(1, CR.ONE.subtract(CR.PHI).add(CR.PHI.sqrt()).multiply(5));
  }
}
