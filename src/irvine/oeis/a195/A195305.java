package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195305
 * @author Gregory Morse
 */
public class A195305 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195305() {
    super(1, CR.valueOf(9), CR.valueOf(16), Measure.B);
  }
}
