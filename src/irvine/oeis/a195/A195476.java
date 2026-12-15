package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195476
 * @author Gregory Morse
 */
public class A195476 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195476() {
    super(1, CR.valueOf(1), CR.valueOf(3), Measure.B);
  }
}
