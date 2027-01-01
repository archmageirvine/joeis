package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133918 Decimal expansion of the real fixed point of the tanhc function.
 * @author Gregory Morse
 */
public class A133918 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133918() {
    super(0, CR.valueOf(0.75), CR.ONE,
      x -> x.tanh().subtract(x.square()));
  }
}
