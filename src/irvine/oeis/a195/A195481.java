package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195481
 * @author Gregory Morse
 */
public class A195481 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195481() {
    super(1, CR.valueOf(4), CR.valueOf(5), Measure.C);
  }
}
