package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195452 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(2,3,sqrt(13)).
 * @author Gregory Morse
 */
public class A195452 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195452() {
    super(1, CR.FOUR, CR.NINE, Measure.C);
  }
}
