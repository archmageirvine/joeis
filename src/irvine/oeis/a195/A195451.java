package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195451
 * @author Gregory Morse
 */
public class A195451 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195451() {
    super(1, CR.valueOf(4), CR.valueOf(9), Measure.B);
  }
}
