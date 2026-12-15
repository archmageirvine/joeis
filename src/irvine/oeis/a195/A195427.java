package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195427
 * @author Gregory Morse
 */
public class A195427 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195427() {
    super(2, CR.valueOf(49), CR.valueOf(576), Measure.C);
  }
}
