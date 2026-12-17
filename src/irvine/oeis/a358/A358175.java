package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358175 a(1) = 1, a(2) = 2; a(3) = 3; for n &gt; 3, a(n) is the smallest positive number not occurring earlier that shares a factor with Sum_{k=1..n-1} A001065(a(k)), where A001065(m) is the sum of the proper divisors of m.
 * @author Gregory Morse
 */
public class A358175 extends GreedySharedFactors {

  private Z mSum = Z.ONE;

  /** Construct the sequence. */
  public A358175() {
    super(1, 2, 3);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    mSum = mSum.add(Functions.SIGMA1.z(y).subtract(y));
    return new Z[] {mSum};
  }
}
