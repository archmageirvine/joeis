package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195483
 * @author Gregory Morse
 */
public class A195483 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195483() {
    super(0, CR.valueOf(2), CR.valueOf(5), Measure.A);
  }
}
