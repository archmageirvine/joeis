package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195483 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(sqrt(2),sqrt(5),sqrt(7)).
 * @author Gregory Morse
 */
public class A195483 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195483() {
    super(0, CR.valueOf(2), CR.valueOf(5), Measure.A);
  }
}
