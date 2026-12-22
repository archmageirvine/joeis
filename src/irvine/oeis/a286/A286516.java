package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a195.A195441;

/**
 * A286516 a(n) = b(2*n-1)/b(2*n) where b(n) = A195441(n-1) = denominator(Bernoulli_{n}(x) - Bernoulli_{n}).
 * @author Gregory Morse
 */
public class A286516 extends LambdaSequence {

  /** Construct the sequence. */
  public A286516() {
    this(DirectSequence.forceCreate(0, new A195441()));
  }

  private A286516(final DirectSequence a195441) {
    super(1, n -> {
      final Q value = new Q(a195441.a(Z.valueOf(2).multiply(n).subtract(2)), a195441.a(Z.valueOf(2).multiply(n)
        .subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
