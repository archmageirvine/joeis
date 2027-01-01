package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A389495 Decimal expansion of x such that exp(x) - arccot(x) = 0.
 * @author Gregory Morse
 */
public class A389495 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A389495() {
    super(0, CR.valueOf(0.25), CR.valueOf(0.375),
      x -> x.exp().tan().multiply(x).subtract(1));
  }
}
