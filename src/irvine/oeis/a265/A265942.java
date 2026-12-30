package irvine.oeis.a265;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A265942 G.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n * A(-n*x).
 * @author Gregory Morse
 */
public class A265942 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = Z.ONE;
    for (int j = 1; j < n; ++j) {
      sum = sum.add(mA.get(j).multiply(Z.valueOf(j - n - 1).pow(j)));
    }
    final Z res = n > 0 && (n & 1) == 0 ? sum.negate() : sum;
    mA.add(res);
    return res;
  }
}
