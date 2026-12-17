package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;
import java.util.function.IntFunction;

/**
 * A291698 a(n) = [x^n] Product_{k&gt;=1} (1 + n*x^k).
 * @author Gregory Morse
 */
public class A291698 extends Sequence0 {

  private final A008289 mPartitions = new A008289();
  private final IntFunction<Z> mWeight;
  private int mN = -1;

  protected A291698(final IntFunction<Z> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A291698() {
    this(Z::valueOf);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z w = mWeight.apply(mN);
    Z sum = Z.ZERO;
    for (int k = (Functions.SQRT.i(8L * mN + 1) - 1) / 2; k > 0; --k) {
      sum = sum.add(mPartitions.a(mN, k)).multiply(w);
    }
    return sum;
  }
}
