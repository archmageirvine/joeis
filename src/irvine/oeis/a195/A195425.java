package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195425
 * @author Gregory Morse
 */
public class A195425 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195425() {
    super(1, CR.valueOf(49), CR.valueOf(576), Measure.A);
  }
}
