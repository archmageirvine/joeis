package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195305 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(3,4,5).
 * @author Gregory Morse
 */
public class A195305 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195305() {
    super(1, CR.NINE, CR.valueOf(16), Measure.B);
  }
}
