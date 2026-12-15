package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195486
 * @author Gregory Morse
 */
public class A195486 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195486() {
    super(0, CR.valueOf(2), CR.valueOf(5), Measure.NORMALIZED);
  }
}
