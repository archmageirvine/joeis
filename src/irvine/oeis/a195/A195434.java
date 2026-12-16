package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195434 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(1,2,sqrt(5)).
 * @author Gregory Morse
 */
public class A195434 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195434() {
    super(0, CR.valueOf(1), CR.valueOf(4), Measure.A);
  }
}
