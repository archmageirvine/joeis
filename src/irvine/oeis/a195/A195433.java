package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195433 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(1,1,sqrt(2)).
 * @author Gregory Morse
 */
public class A195433 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195433() {
    super(0, CR.ONE, CR.ONE, Measure.A);
  }
}
