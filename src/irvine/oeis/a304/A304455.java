package irvine.oeis.a304;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304455 Number of steps in the reduction to a multiset of size 1 of the multiset of prime factors of n, obtained by repeatedly taking the multiset of multiplicities.
 * @author Gregory Morse
 */
public class A304455 extends LambdaSequence {

  /** Construct the sequence. */
  public A304455() {
    super(1, n -> {
      final int[] e = FactorUtils.primeSignature(Z.valueOf(n));
      if (e.length == 0 || (e.length == 1 && e[0] == 1)) {
        return Z.ZERO;
      }
      int steps = 1;
      int len = e.length;
      while (len > 1) {
        Arrays.sort(e, 0, len);
        int count = 0;
        for (int i = 0; i < len; ) {
          final int start = i++;
          while (i < len && e[i] == e[start]) {
            ++i;
          }
          e[count++] = i - start;
        }
        len = count;
        ++steps;
      }
      return Z.valueOf(steps);
    });
  }
}
