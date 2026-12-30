package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087934 a(n) is the least k&gt;=0 such that P(x)=(x-1)*(x-2)*..(x-n)-k has only 1 real root if n is odd, only 2 real roots if n is even.
 * @author Gregory Morse
 */
public class A087934 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ZERO;
    }
    if (mN == 4) {
      return Z.ONE; // The central maximum is 9/16.
    }
    // |P(x+1)/P(x)| = x/(n-x), so the outermost positive interior
    // peak dominates. For even n fold the reflected pair of peaks
    // together by using u = x*(n+1-x) and pairing the factors.
    final boolean even = (mN & 1) == 0;
    final int degree = even ? mN / 2 : mN;
    Q lo = even ? new Q(2L * (mN - 1)) : Q.ONE;
    Q hi = even ? new Q(3L * (mN - 2)) : Q.TWO;
    while (true) {
      // An integral peak value forces an integral maximizer: its
      // conjugates must also be maxima of this monic (up to sign)
      // polynomial, and the folded peak is unique. Test integers first.
      final Q mid = lo.add(hi).divide(2);
      final Q x = hi.subtract(lo).compareTo(Q.ONE) > 0 ? new Q(mid.floor()) : mid;
      Q value = Q.ONE;
      Q upper = Q.ONE;
      Q slope = Q.ZERO;
      for (int k = 1; k <= degree; ++k) {
        final long root = even ? k * (mN + 1L - k) : k;
        final Q d = x.subtract(root);
        value = value.multiply(d.abs());
        slope = slope.add(d.reciprocal());
        upper = upper.multiply(d.signum() > 0 ? hi.subtract(root) : lo.subtract(root).negate());
      }
      if (slope.isZero() || value.floor().equals(upper.floor())) {
        return value.floor().add(1);
      }
      if (slope.signum() > 0) {
        lo = x;
      } else {
        hi = x;
      }
    }
  }
}
