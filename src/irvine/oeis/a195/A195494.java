package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195494
 * @author Gregory Morse
 */
public class A195494 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195494() {
    super(0, CR.ONE, CR.PHI, Measure.NORMALIZED);
  }
}
