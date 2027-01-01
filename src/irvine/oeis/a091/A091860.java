package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A091860 a(1)=1, a(n)=sum(i=1,n-1,b(i)) where b(i)=0 if a(i) and a(n-i) are both even, b(i)=1 otherwise.
 * @author Gregory Morse
 */
public class A091860 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A091860() {
    super(1, new long[] {1}, (n, a) -> {
      long count = 0;
      for (long k = 1; 2 * k <= n; ++k) {
        final Z x = a.apply(k);
        final Z y = a.apply(n - k);
        if (x.isOdd() || y.isOdd()) {
          count += 2 * k == n ? 1 : 2;
        }
      }
      return Z.valueOf(count);
    });
  }
}
