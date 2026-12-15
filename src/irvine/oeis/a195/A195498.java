package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195498
 * @author Gregory Morse
 */
public class A195498 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195498() {
    super(0, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.NORMALIZED);
  }
}
