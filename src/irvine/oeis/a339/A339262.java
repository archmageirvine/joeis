package irvine.oeis.a339;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A339262 Decimal expansion of the maximum possible volume of a polyhedron with 10 vertices inscribed in the unit sphere.
 * @author Gregory Morse
 */
public class A339262 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A339262() {
    super(1, CR.TWO.sqrt().add(CR.TWO.sqrt().multiply(6).add(38).sqrt()).add(3).multiply(16).divide(81));
  }
}
