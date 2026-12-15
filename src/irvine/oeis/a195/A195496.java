package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195496
 * @author Gregory Morse
 */
public class A195496 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195496() {
    super(1, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.B);
  }
}
