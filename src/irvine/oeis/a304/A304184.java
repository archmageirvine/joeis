package irvine.oeis.a304;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A304184 G.f. A(x) satisfies: 0 = [x^n] (1+x)^(n*(n-1)/2) / A(x) for n&gt;0.
 * @author Gregory Morse
 */
public class A304184 extends Sequence0 {

  private final UnaryOperator<Z> mExponent;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  protected A304184(final UnaryOperator<Z> exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A304184() {
    this(n -> n.multiply(n.subtract(1)).divide2());
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      mB.add(Z.ONE);
      return Z.ONE;
    }
    // B = 1/A. First force [x^n] (1+x)^e B to vanish, then use AB = 1.
    final Z e = mExponent.apply(Z.valueOf(n));
    Z bin = Z.ONE;
    Z b = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      bin = bin.multiply(e.subtract(k - 1)).divide(k);
      b = b.subtract(bin.multiply(mB.get(n - k)));
    }
    mB.add(b);
    Z a = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      a = a.subtract(mB.get(k).multiply(mA.get(n - k)));
    }
    mA.add(a);
    return a;
  }
}
