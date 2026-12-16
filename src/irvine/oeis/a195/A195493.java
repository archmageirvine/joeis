package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195493 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(r),r), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195493 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195493() {
    super(0, CR.ONE, CR.PHI, Measure.C);
  }
}
