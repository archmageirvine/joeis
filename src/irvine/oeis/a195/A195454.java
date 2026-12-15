package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195454
 * @author Gregory Morse
 */
public class A195454 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195454() {
    super(0, CR.valueOf(2), CR.valueOf(3), Measure.A);
  }
}
