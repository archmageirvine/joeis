package irvine.oeis.a246;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A246680 Permutation of natural numbers, even bisection of A246676 halved: a(n) = A246676(2*n)/2.
 * @author Gregory Morse
 */
public class A246680 extends LambdaSequence {

  /** Construct the sequence. */
  public A246680() {
    this(DirectSequence.forceCreate(1, new A246676()));
  }

  private A246680(final DirectSequence a246676) {
    super(1, n -> {
      final Q value = new Q(a246676.a(Z.valueOf(2).multiply(n)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
