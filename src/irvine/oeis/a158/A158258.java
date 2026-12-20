package irvine.oeis.a158;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A158258 L.g.f.: exp(Sum_{n&gt;=1} a(n)*x^n/n) = 1 + x*exp(Sum_{n&gt;=1} Lucas(n)*a(n)*x^n/n) where Lucas(n) = A000204(n).
 * @author Gregory Morse
 */
public class A158258 extends Sequence1 {

  private final List<Z> mG = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO));
  private final IntFunction<Z> mWeight;

  protected A158258(final IntFunction<Z> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A158258() {
    this(n -> Functions.LUCAS.z(n));
  }

  @Override
  public Z next() {
    final int n = mG.size();
    // Logarithmic derivatives of 1+xG and G, in that order.
    Z a = mG.get(n - 1).multiply(n);
    for (int k = 1; k < n; ++k) {
      a = a.subtract(mA.get(k).multiply(mG.get(n - 1 - k)));
    }
    mA.add(a);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mWeight.apply(k).multiply(mA.get(k)).multiply(mG.get(n - k)));
    }
    mG.add(sum.divide(n));
    return a;
  }
}
