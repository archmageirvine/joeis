package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358201 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that shares a factor with sigma(max_{k=1..n-1}a(k)).
 * @author Gregory Morse
 */
public class A358201 extends GreedySharedFactors {

  private Z mMax = Z.TWO;

  /** Construct the sequence. */
  public A358201() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    mMax = mMax.max(y);
    return new Z[] {Functions.SIGMA1.z(mMax)};
  }
}
