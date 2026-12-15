package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195445
 * @author Gregory Morse
 */
public class A195445 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195445() {
    super(0, CR.valueOf(1), CR.valueOf(4), Measure.NORMALIZED);
  }
}
