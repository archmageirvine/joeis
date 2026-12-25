package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171801 O.g.f.: Sum_{n&gt;=0} (n+1)*2^(n^2)*x^n/(1 - 2^n*x)^n.
 * @author Gregory Morse
 */
public class A171801 extends LambdaSequence {

  /** Construct the sequence. */
  public A171801() {
    super(0, A171801::compute);
  }

  private static Z compute(final long n) {
    if (n < 2) {
      return n == 0 ? Z.ONE : Z.FOUR;
    }
    final Z p = Z.TWO.pow(n);
    return p.multiply(p.multiply(n + 1).add(2)).multiply(p.add(1).pow(n - 2));
  }
}
