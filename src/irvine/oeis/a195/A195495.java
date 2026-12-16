package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195495 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(r-1,r,sqrt(3)), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195495 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195495() {
    super(0, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.A);
  }
}
