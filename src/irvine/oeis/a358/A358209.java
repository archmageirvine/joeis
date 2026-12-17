package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358209 a(1) = 1; a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that shares a factor with A024916(n-1) = Sum_{k=1..n-1} sigma(k).
 * @author Gregory Morse
 */
public class A358209 extends GreedySharedFactors {

  private Z mSum = Z.ONE;
  private Z mN = Z.TWO;

  /** Construct the sequence. */
  public A358209() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    final Z k = mN;
    mN = mN.add(1);
    mSum = mSum.add(Functions.SIGMA1.z(k));
    return new Z[] {mSum};
  }
}
