package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195472
 * @author Gregory Morse
 */
public class A195472 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195472() {
    super(1, CR.valueOf(1), CR.valueOf(2), Measure.B);
  }
}
