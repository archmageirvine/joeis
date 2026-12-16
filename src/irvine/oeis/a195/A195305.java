package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195305 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(3,4,5).
 * @author Gregory Morse
 */
public class A195305 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195305() {
    super(1, CR.valueOf(9), CR.valueOf(16), Measure.B);
  }
}
