package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195435 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(1,2,sqrt(5)).
 * @author Gregory Morse
 */
public class A195435 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195435() {
    super(1, CR.valueOf(1), CR.valueOf(4), Measure.B);
  }
}
