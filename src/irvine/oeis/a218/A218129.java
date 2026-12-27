package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a217.A217290;

/**
 * A218129 2^(((c - 2)^2 + (c - 2))/2) + n = a(n), where c are the positive solutions to {y in N | 2*cos(2*Pi/y) is in Z}; c = {1,2,3,4,6}.
 * @author Georg Fischer, Gregory Morse
 */
public class A218129 extends FiniteSequence {

  /** Construct the sequence. */
  public A218129() {
    super(0, FINITE, new Z[0]);
    for (final Z c : new A217290().getInitTerms()) {
      if (c.signum() > 0) {
        final int k = c.intValueExact() - 1;
        add(Z.ONE.shiftLeft(k * (k - 1) / 2).add(size()));
      }
    }
  }
}
