package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195485
 * @author Gregory Morse
 */
public class A195485 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195485() {
    super(1, CR.valueOf(2), CR.valueOf(5), Measure.C);
  }
}
