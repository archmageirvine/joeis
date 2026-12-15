package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195430
 * @author Gregory Morse
 */
public class A195430 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195430() {
    super(2, CR.valueOf(64), CR.valueOf(225), Measure.B);
  }
}
