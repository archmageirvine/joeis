package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195414
 * @author Gregory Morse
 */
public class A195414 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195414() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.C);
  }
}
