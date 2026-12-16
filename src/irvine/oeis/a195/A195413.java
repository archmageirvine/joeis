package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195413 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(5,12,13).
 * @author Gregory Morse
 */
public class A195413 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195413() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.B);
  }
}
