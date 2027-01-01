package irvine.oeis.a364;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A364931 Decimal expansion of the solution to 1 / (1 + e^(-x)) = x.
 * @author Gregory Morse
 */
public class A364931 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A364931() {
    super(0, CR.ZERO, CR.ONE,
      x -> x.multiply(x.negate().exp().add(1)).subtract(1));
  }
}
