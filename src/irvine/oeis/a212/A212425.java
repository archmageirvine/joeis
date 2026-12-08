package irvine.oeis.a212;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A212425 G.f. satisfies: A(x) = ( x + A(A(x)) )^3 where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^(8*n-5).
 * @author Gregory Morse
 */
public class A212425 extends Sequence1 {

  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mQ = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mPowers = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int e, final int n) {
      if (n == 0) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      // Logarithmic derivative of B^e, with B(0)=1.
      for (int j = 1; j <= n; ++j) {
        total = total.add(mB.get(j).multiply(get(e, n - j)).multiply((e + 1L) * j - n));
      }
      return total.divide(n);
    }
  };

  @Override
  public Z next() {
    final int n = mB.size();
    if (n == 0) {
      mB.add(Z.ONE);
      return Z.ONE;
    }
    // Set A(x)=x^3 B(x^8). Then B=(1+x Q)^3 and
    // Q=B^3 B(x^3 B^8)=Sum_{j>=0} b(j)*x^(3*j)*B^(8*j+3).
    Z q = Z.ZERO;
    for (int j = 0; 3 * j < n; ++j) {
      q = q.add(mB.get(j).multiply(mPowers.get(8 * j + 3, n - 1 - 3 * j)));
    }
    mQ.add(q);
    Z square = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      square = square.add(mQ.get(j).multiply(mQ.get(n - 1 - j)));
    }
    mSquare.add(square);
    Z result = q.multiply(3);
    if (n >= 2) {
      result = result.add(mSquare.get(n - 2).multiply(3));
    }
    for (int j = 0; j <= n - 3; ++j) {
      result = result.add(mQ.get(j).multiply(mSquare.get(n - 3 - j)));
    }
    mB.add(result);
    return result;
  }
}
