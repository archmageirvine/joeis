package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195436
 * @author Gregory Morse
 */
public class A195436 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195436() {
    super(0, CR.valueOf(1), CR.valueOf(1), Measure.NORMALIZED);
  }
}
