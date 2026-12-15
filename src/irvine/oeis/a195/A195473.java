package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195473
 * @author Gregory Morse
 */
public class A195473 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195473() {
    super(0, CR.valueOf(1), CR.valueOf(2), Measure.C);
  }
}
