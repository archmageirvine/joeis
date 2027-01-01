package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A352771 Decimal expansion of the unique real solution to exp(x) = 1/x - 1.
 * @author Gregory Morse
 */
public class A352771 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A352771() {
    super(0, CR.ZERO, CR.ONE,
      x -> x.exp().add(1).multiply(x).subtract(1));
  }
}
