package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195413
 * @author Gregory Morse
 */
public class A195413 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195413() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.B);
  }
}
