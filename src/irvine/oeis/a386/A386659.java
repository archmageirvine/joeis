package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedSeriesPowerSequence;

/**
 * A386659 G.f. A(x) satisfies A(x^3) = A(x)^3/(1 + 3*A(x)).
 * @author Gregory Morse
 */
public class A386659 extends DilatedSeriesPowerSequence {

  /** Construct the sequence. */
  public A386659() {
    super(1, 3, 3);
  }

  @Override
  protected Z right(final int n) {
    Z sum = Z.ZERO;
    for (int j = 0; 3 * j < n; ++j) {
      sum = sum.add(coefficient(j, 1).multiply(coefficient(n - 3 * j - 1, 1)));
    }
    return sum.multiply(3).add(n % 3 == 0 ? coefficient(n / 3, 1) : Z.ZERO);
  }
}
