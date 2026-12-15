package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195484
 * @author Gregory Morse
 */
public class A195484 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195484() {
    super(1, CR.valueOf(2), CR.valueOf(5), Measure.B);
  }
}
