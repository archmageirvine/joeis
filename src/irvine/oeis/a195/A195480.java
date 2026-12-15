package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195480
 * @author Gregory Morse
 */
public class A195480 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195480() {
    super(1, CR.valueOf(4), CR.valueOf(5), Measure.B);
  }
}
