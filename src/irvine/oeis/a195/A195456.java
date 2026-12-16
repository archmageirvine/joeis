package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195456 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(sqrt(2),sqrt(3),sqrt(5)).
 * @author Gregory Morse
 */
public class A195456 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195456() {
    super(1, CR.valueOf(2), CR.valueOf(3), Measure.C);
  }
}
