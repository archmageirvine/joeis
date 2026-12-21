package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a058.A058312;
import irvine.oeis.a058.A058313;

/**
 * A130679 a(n) = (n+1+(-1)^n)*A024167(n), related to alternating harmonic sums.
 * @author Gregory Morse
 */
public class A130679 extends LambdaSequence {

  /** Construct the sequence. */
  public A130679() {
    this(DirectSequence.forceCreate(1, new A058312()), DirectSequence.forceCreate(1, new A058313()));
  }

  private A130679(final DirectSequence a058312, final DirectSequence a058313) {
    super(1, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n).multiply(Z.valueOf(n).add(1).add(Z.valueOf(-1).pow(n)))
        .multiply(a058313.a(Z.valueOf(n))), a058312.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
