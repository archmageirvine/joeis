package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195447
 * @author Gregory Morse
 */
public class A195447 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195447() {
    super(1, CR.valueOf(1), CR.valueOf(9), Measure.B);
  }
}
