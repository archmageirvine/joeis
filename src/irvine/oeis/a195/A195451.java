package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195451 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(2,3,sqrt(13)).
 * @author Gregory Morse
 */
public class A195451 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195451() {
    super(1, CR.FOUR, CR.NINE, Measure.B);
  }
}
