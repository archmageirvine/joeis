package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195444
 * @author Gregory Morse
 */
public class A195444 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195444() {
    super(1, CR.valueOf(1), CR.valueOf(4), Measure.C);
  }
}
