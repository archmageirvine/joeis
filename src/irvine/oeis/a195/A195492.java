package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195492
 * @author Gregory Morse
 */
public class A195492 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195492() {
    super(1, CR.ONE, CR.PHI, Measure.B);
  }
}
