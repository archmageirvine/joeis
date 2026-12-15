package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195434
 * @author Gregory Morse
 */
public class A195434 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195434() {
    super(0, CR.valueOf(1), CR.valueOf(4), Measure.A);
  }
}
