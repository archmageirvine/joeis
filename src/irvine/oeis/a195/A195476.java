package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195476 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(3),2).
 * @author Gregory Morse
 */
public class A195476 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195476() {
    super(1, CR.valueOf(1), CR.valueOf(3), Measure.B);
  }
}
