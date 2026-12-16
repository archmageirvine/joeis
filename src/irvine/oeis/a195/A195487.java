package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195487 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(sqrt(7),3,4).
 * @author Gregory Morse
 */
public class A195487 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195487() {
    super(1, CR.valueOf(7), CR.valueOf(9), Measure.A);
  }
}
