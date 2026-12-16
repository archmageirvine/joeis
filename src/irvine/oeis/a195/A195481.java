package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195481 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(2,sqrt(5),3).
 * @author Gregory Morse
 */
public class A195481 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195481() {
    super(1, CR.valueOf(4), CR.valueOf(5), Measure.C);
  }
}
