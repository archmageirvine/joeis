package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195496 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(r-1,r,sqrt(3)), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195496 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195496() {
    super(1, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.B);
  }
}
