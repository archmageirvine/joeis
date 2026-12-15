package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195482
 * @author Gregory Morse
 */
public class A195482 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195482() {
    super(0, CR.valueOf(4), CR.valueOf(5), Measure.NORMALIZED);
  }
}
