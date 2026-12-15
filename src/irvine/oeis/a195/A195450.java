package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195450
 * @author Gregory Morse
 */
public class A195450 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195450() {
    super(1, CR.valueOf(4), CR.valueOf(9), Measure.A);
  }
}
