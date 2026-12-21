package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396613 Decimal expansion of the mean distance from the center to the interior points of a regular icosahedron of unit volume.
 * @author Gregory Morse
 */
public class A396613 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396613() {
    super(0, CR.FIVE
      .add(CR.FIVE.sqrt()).divide(2).sqrt().divide(4)
      .subtract(CR.NINE
        .add(CR.FIVE.sqrt().multiply(4)).multiply(CR.PI).divide(180))
      .add(CR.valueOf(23)
        .add(CR.FIVE.sqrt().multiply(9)).multiply(ComputableReals.SINGLETON.asinh(CR.FIVE.sqrt()
            .subtract(1).divide(2))).divide(24)).divide(CR.ONE
        .add(CR.FIVE.sqrt().divide(3)).multiply(10).pow(CR.ONE_THIRD)));
  }
}
