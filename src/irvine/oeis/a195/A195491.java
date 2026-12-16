package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195491 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(r),r), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195491 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195491() {
    super(0, CR.ONE, CR.PHI, Measure.A);
  }
}
