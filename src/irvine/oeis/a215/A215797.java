package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A215797 Numbers k such that k*(k+1)/2 + 1 is a power of 2.
 * @author Georg Fischer, Gregory Morse
 */
public class A215797 extends FiniteSequence {

  /** Construct the sequence. */
  public A215797() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A215795().getInitTerms()) {
      add(Z.ONE.shiftLeft(k.intValueExact() + 3).subtract(7).sqrt().divide2());
    }
  }
}
