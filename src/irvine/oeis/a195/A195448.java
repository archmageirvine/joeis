package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195448 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(1,3,sqrt(10)).
 * @author Gregory Morse
 */
public class A195448 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195448() {
    super(1, CR.valueOf(1), CR.valueOf(9), Measure.C);
  }
}
