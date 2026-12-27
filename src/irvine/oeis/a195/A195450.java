package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195450 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(2,3,sqrt(13)).
 * @author Gregory Morse
 */
public class A195450 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195450() {
    super(1, CR.FOUR, CR.NINE, Measure.A);
  }
}
