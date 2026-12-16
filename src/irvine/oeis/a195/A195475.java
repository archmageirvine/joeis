package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195475 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(3),2) and angles 30,60,90.
 * @author Gregory Morse
 */
public class A195475 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195475() {
    super(0, CR.valueOf(1), CR.valueOf(3), Measure.A);
  }
}
