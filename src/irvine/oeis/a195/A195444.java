package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195444 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(1,2,sqrt(5)).
 * @author Gregory Morse
 */
public class A195444 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195444() {
    super(1, CR.valueOf(1), CR.valueOf(4), Measure.C);
  }
}
