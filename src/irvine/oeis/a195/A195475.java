package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195475
 * @author Gregory Morse
 */
public class A195475 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195475() {
    super(0, CR.valueOf(1), CR.valueOf(3), Measure.A);
  }
}
