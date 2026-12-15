package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195452
 * @author Gregory Morse
 */
public class A195452 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195452() {
    super(1, CR.valueOf(4), CR.valueOf(9), Measure.C);
  }
}
