package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195492 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(r),r), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195492 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195492() {
    super(1, CR.ONE, CR.PHI, Measure.B);
  }
}
