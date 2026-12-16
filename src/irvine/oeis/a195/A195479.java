package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195479 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(2,sqrt(5),3).
 * @author Gregory Morse
 */
public class A195479 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195479() {
    super(1, CR.valueOf(4), CR.valueOf(5), Measure.A);
  }
}
