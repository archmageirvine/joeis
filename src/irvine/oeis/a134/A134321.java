package irvine.oeis.a134;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a131.A131038;

/**
 * A134321 Positive integers with the same number of non-isolated divisors as isolated divisors. A divisor k of n is non-isolated if k-1 and/or k+1 also divides n. A divisor k of n is isolated if neither k-1 nor k+1 divides n.
 * @author Gregory Morse
 */
public class A134321 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A134321() {
    super(1, 1, n -> {
      int balance = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        balance += A131038.isIsolated(n, d.longValue()) ? 1 : -1;
      }
      return balance == 0;
    });
  }
}
