package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195455
 * @author Gregory Morse
 */
public class A195455 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195455() {
    super(1, CR.valueOf(2), CR.valueOf(3), Measure.B);
  }
}
