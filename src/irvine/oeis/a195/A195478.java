package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195478
 * @author Gregory Morse
 */
public class A195478 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195478() {
    super(0, CR.valueOf(1), CR.valueOf(3), Measure.NORMALIZED);
  }
}
