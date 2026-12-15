package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195428
 * @author Gregory Morse
 */
public class A195428 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195428() {
    super(0, CR.valueOf(49), CR.valueOf(576), Measure.NORMALIZED);
  }
}
