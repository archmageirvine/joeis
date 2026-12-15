package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195433
 * @author Gregory Morse
 */
public class A195433 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195433() {
    super(0, CR.valueOf(1), CR.valueOf(1), Measure.A);
  }
}
