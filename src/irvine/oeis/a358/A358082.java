package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358082 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that shares a factor with Sum_{k=1..n-1} sigma(a(k)).
 * @author Gregory Morse
 */
public class A358082 extends GreedySharedFactors {

  private Z mSum = Z.ONE;

  /** Construct the sequence. */
  public A358082() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    mSum = mSum.add(Functions.SIGMA1.z(y));
    return new Z[] {mSum};
  }
}
