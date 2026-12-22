package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001651;

/**
 * A261543 Numbers of the form (prime(k) + Fibonacci(k))/2.
 * @author Gregory Morse
 */
public class A261543 extends LambdaSequence {

  /** Construct the sequence. */
  public A261543() {
    this(DirectSequence.forceCreate(1, new A001651()));
  }

  private A261543(final DirectSequence a001651) {
    super(1, n -> {
      final Q value = new Q(Functions.PRIME.z(a001651.a(Z.valueOf(n).add(1)))
        .add(Functions.FIBONACCI.z(a001651.a(Z.valueOf(n).add(1)))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
