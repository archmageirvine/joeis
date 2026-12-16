package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195431 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(8,15,17).
 * @author Gregory Morse
 */
public class A195431 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195431() {
    super(1, CR.valueOf(64), CR.valueOf(225), Measure.C);
  }
}
