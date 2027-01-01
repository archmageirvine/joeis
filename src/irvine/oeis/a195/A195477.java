package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195477 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(3),2).
 * @author Gregory Morse
 */
public class A195477 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195477() {
    super(0, CR.ONE, CR.THREE, Measure.C);
  }
}
