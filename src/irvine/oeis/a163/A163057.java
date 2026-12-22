package irvine.oeis.a163;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;

/**
 * A163057 An alternating sum from the n-th odd number up to the n-th odd prime.
 * @author Gregory Morse
 */
public class A163057 extends LambdaSequence {

  /** Construct the sequence. */
  public A163057() {
    this(DirectSequence.create(new A000040()));
  }

  private A163057(final DirectSequence a000040) {
    super(1, n -> {
      final Q value = new Q(1, 2).multiply(Z.valueOf(2).multiply(n).add(-1).add(a000040.a(Z.valueOf(n).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
