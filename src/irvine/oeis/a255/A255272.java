package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A255272 Decimal expansion of the second smallest positive root of tan(x) = x.
 * @author Gregory Morse
 */
public class A255272 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A255272() {
    super(1, CR.valueOf(7.5), CR.valueOf(7.8125),
      x -> x.tan().subtract(x));
  }
}
