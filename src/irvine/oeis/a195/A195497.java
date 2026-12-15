package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195497
 * @author Gregory Morse
 */
public class A195497 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195497() {
    super(0, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.C);
  }
}
