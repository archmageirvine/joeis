package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195427 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(7,24,25).
 * @author Gregory Morse
 */
public class A195427 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195427() {
    super(2, CR.valueOf(49), CR.valueOf(576), Measure.C);
  }
}
