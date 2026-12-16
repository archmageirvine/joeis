package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195412 Decimal expansion of shortest length, (A), of segment from side AB through centroid to side AC in right triangle ABC with sidelengths (a,b,c)=(5,12,13).
 * @author Gregory Morse
 */
public class A195412 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195412() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.A);
  }
}
