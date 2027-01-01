package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195473 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(2),sqrt(3)).
 * @author Gregory Morse
 */
public class A195473 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195473() {
    super(0, CR.ONE, CR.TWO, Measure.C);
  }
}
