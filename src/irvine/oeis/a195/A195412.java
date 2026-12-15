package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195412
 * @author Gregory Morse
 */
public class A195412 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195412() {
    super(1, CR.valueOf(25), CR.valueOf(144), Measure.A);
  }
}
