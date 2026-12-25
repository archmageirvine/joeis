package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a074.A074206;
import irvine.oeis.transform.EulerTransform;

/**
 * A308283 G.f. A(x) satisfies: A(x) = (1/(1 - x)) * A(x^3)*A(x^5)*A(x^7)* ... *A(x^(2*k-1))* ...
 * @author Gregory Morse
 */
public class A308283 extends EulerTransform {

  private static LambdaSequence exponents(final boolean plus) {
    final DirectSequence factors = DirectSequence.create(0, new A074206());
    return new LambdaSequence(1, n -> {
      if ((n & 1) == 1) {
        return factors.a(n);
      }
      return plus && (n & 3) == 2 ? factors.a(n / 2).negate() : Z.ZERO;
    });
  }

  /**
   * Construct the transform with a choice of factors.
   * @param plus true for factors 1+x^k, false for reciprocals of 1-x^k
   */
  protected A308283(final boolean plus) {
    super(exponents(plus), 1);
  }

  /** Construct the sequence. */
  public A308283() {
    this(false);
  }
}
