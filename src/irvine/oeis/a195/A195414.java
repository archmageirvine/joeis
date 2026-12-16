package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195414 Decimal expansion of shortest length, (C), of segment from side CA through centroid to side CB in right triangle ABC with sidelengths (a,b,c)=(5,12,13).
 * @author Gregory Morse
 */
public class A195414 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195414() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.C);
  }
}
