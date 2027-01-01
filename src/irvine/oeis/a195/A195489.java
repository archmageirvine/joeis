package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195489 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(sqrt(7),3,4).
 * @author Gregory Morse
 */
public class A195489 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195489() {
    super(1, CR.SEVEN, CR.NINE, Measure.C);
  }
}
