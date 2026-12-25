package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317243 a(n) is the number of open intervals (m, m+1) containing at least one fraction n/k, where m and k are integers between 1 and n.
 * @author Gregory Morse
 */
public class A317243 extends LambdaSequence {

  /** Construct the sequence. */
  public A317243() {
    super(1, A317243::intervals);
  }

  private static Z intervals(final long n) {
    long count = 0;
    long k = 1;
    while (true) {
      final long q = n / k;
      final long last = n / q;
      if (last > k || n % k != 0) {
        ++count;
      }
      if (last == n) {
        return Z.valueOf(count);
      }
      k = last + 1;
    }
  }
}
