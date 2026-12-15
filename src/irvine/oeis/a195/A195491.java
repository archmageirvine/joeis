package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195491
 * @author Gregory Morse
 */
public class A195491 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195491() {
    super(0, CR.ONE, CR.PHI, Measure.A);
  }
}
