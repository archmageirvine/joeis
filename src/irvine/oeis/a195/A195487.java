package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195487
 * @author Gregory Morse
 */
public class A195487 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195487() {
    super(1, CR.valueOf(7), CR.valueOf(9), Measure.A);
  }
}
