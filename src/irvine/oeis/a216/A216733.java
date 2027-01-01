package irvine.oeis.a216;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A216733 a(1)=1; thereafter a(n) = (n/2)*Sum_{i=1..n-1} K(i,n-i)*a(i)*a(n-i), where K(i,j)=i/j+j/i+2.
 * @author Gregory Morse
 */
public class A216733 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A216733() {
    super(1, new long[] {1}, (n, a) -> {
      // K(k,n-k) = n^2 / (k*(n-k)).
      Q sum = Q.ZERO;
      for (long k = 1; k < n; ++k) {
        sum = sum.add(new Q(a.apply(k).multiply(a.apply(n - k)), k * (n - k)));
      }
      return sum.multiply(Z.valueOf(n).pow(3)).divide(2).toZ();
    });
  }
}
