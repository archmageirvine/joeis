package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304438 Coefficient of s(y) in p(|y|), where s is Schur functions, p is power-sum symmetric functions, y is the integer partition with Heinz number n, and |y| = Sum y_i.
 * @author Gregory Morse
 */
public class A304438 extends LambdaSequence {
  /** Construct the sequence. */
  public A304438() {
    super(1, n -> hookSign(Z.valueOf(n)));
  }

  private static Z hookSign(final Z n) {
    if (n.isOne()) {
      return Z.ZERO;
    }
    final Z odd = n.makeOdd();
    final long twos = odd.auxiliary();
    if (odd.isOne()) {
      return (twos & 1) == 1 ? Z.ONE : Z.NEG_ONE;
    }
    return !odd.isPrime() ? Z.ZERO : (twos & 1) == 0 ? Z.ONE : Z.NEG_ONE;
  }
}
