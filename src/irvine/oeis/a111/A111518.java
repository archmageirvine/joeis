package irvine.oeis.a111;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A111518 Sequence is {a(0,n)}, where a(m,0)=1, a(m,n) = a(m-1,n)+a(m,n-1) and a(0,n+1) is such that a(n+1,n+1) = a(0,n).
 * @author Gregory Morse
 */
public class A111518 extends Sequence0 {

  private final List<Z> mBoundary = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mBoundary.size();
    Z term = Z.ONE;
    if (n > 0) {
      // Row m has g.f. A(0,x)/(1-x)^m. Impose a(n,n)=a(0,n-1).
      term = mBoundary.get(n - 1);
      for (int j = 1; j <= n; ++j) {
        term = term.subtract(Binomial.binomial((long) n + j - 1, j).multiply(mBoundary.get(n - j)));
      }
    }
    mBoundary.add(term);
    return term;
  }

  /** Construct the sequence. */
  public A111518() {
    super();
  }
}
