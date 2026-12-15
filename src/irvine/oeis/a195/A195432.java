package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195432
 * @author Gregory Morse
 */
public class A195432 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195432() {
    super(0, CR.valueOf(64), CR.valueOf(225), Measure.NORMALIZED);
  }
}
