package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195429
 * @author Gregory Morse
 */
public class A195429 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195429() {
    super(1, CR.valueOf(64), CR.valueOf(225), Measure.A);
  }
}
