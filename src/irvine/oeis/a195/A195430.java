package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195430 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(8,15,17).
 * @author Gregory Morse
 */
public class A195430 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195430() {
    super(2, CR.valueOf(64), CR.valueOf(225), Measure.B);
  }
}
