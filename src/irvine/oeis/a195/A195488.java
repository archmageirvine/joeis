package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195488 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(sqrt(7),3,4).
 * @author Gregory Morse
 */
public class A195488 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195488() {
    super(1, CR.valueOf(7), CR.valueOf(9), Measure.B);
  }
}
