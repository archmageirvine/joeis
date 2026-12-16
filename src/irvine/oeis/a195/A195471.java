package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195471 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(2),sqrt(3)).
 * @author Gregory Morse
 */
public class A195471 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195471() {
    super(1, CR.valueOf(1), CR.valueOf(2), Measure.A);
  }
}
