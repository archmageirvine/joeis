package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195484 Decimal expansion of shortest length, (B), of segment from side BC through centroid to side BA in right triangle ABC with sidelengths (a,b,c)=(sqrt(2),sqrt(5),sqrt(7)).
 * @author Gregory Morse
 */
public class A195484 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195484() {
    super(1, CR.valueOf(2), CR.valueOf(5), Measure.B);
  }
}
