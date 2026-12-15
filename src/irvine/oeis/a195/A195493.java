package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195493
 * @author Gregory Morse
 */
public class A195493 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195493() {
    super(0, CR.ONE, CR.PHI, Measure.C);
  }
}
