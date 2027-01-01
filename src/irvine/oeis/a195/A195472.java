package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195472 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(1,sqrt(2),sqrt(3)).
 * @author Gregory Morse
 */
public class A195472 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195472() {
    super(1, CR.ONE, CR.TWO, Measure.B);
  }
}
