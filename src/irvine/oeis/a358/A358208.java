package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358208 a(1) = 1; a(2) = 2; a(3) = 3; for n &gt; 3, a(n) is the smallest positive number not occurring earlier that shares a factor with Sum_{k=1..n-1} A001065(k), where A001065(k) is the sum of the proper divisors of k.
 * @author Gregory Morse
 */
public class A358208 extends GreedySharedFactors {

  private Z mSum = Z.ONE;
  private Z mN = Z.THREE;

  /** Construct the sequence. */
  public A358208() {
    super(1, 2, 3);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    final Z k = mN;
    mN = mN.add(1);
    mSum = mSum.add(Functions.SIGMA1.z(k).subtract(k));
    return new Z[] {mSum};
  }
}
