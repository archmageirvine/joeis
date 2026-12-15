package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195489
 * @author Gregory Morse
 */
public class A195489 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195489() {
    super(1, CR.valueOf(7), CR.valueOf(9), Measure.C);
  }
}
