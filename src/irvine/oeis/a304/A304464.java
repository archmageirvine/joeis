package irvine.oeis.a304;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A304464 Start with the normalized multiset of prime factors of n &gt; 1. Given a multiset, take the multiset of its multiplicities. Repeat this until a multiset of size 1 is obtained. a(n) is the unique element of this multiset.
 * @author Gregory Morse
 */
public class A304464 extends LambdaSequence {

  /** Construct the sequence. */
  public A304464() {
    super(1, n -> {
      final int[] p = PrimeIndexChoices.indices(n);
      int len = p.length;
      while (len > 1) {
        int count = 0;
        for (int i = 0; i < len; ) {
          final int start = i++;
          while (i < len && p[i] == p[start]) {
            ++i;
          }
          p[count++] = i - start;
        }
        len = count;
        Arrays.sort(p, 0, len);
      }
      return len == 0 ? Z.ZERO : Z.valueOf(p[0]);
    });
  }
}
