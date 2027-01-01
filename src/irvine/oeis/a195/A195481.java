package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195481 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(2,sqrt(5),3).
 * @author Gregory Morse
 */
public class A195481 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195481() {
    super(1, CR.FOUR, CR.FIVE, Measure.C);
  }
}
