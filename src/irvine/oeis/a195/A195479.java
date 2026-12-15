package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195479
 * @author Gregory Morse
 */
public class A195479 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195479() {
    super(1, CR.valueOf(4), CR.valueOf(5), Measure.A);
  }
}
