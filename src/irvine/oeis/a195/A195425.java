package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195425 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(7,24,25).
 * @author Gregory Morse
 */
public class A195425 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195425() {
    super(1, CR.valueOf(49), CR.valueOf(576), Measure.A);
  }
}
