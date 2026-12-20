package irvine.oeis.a138;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138339 Smallest index in A138343 which starts a plateau of n consecutive integers.
 * @author Georg Fischer
 */
public class A138339 extends LambdaSequence {

  /** Construct the sequence. */
  public A138339() {
    super(1, n -> {
      final A138343 seq = new A138343();
      final Z[] window = new Z[Math.toIntExact(n)];
      for (int j = 0; j < window.length; ++j) {
        window[j] = seq.next();
      }
      for (long k = 0; ; ++k) {
        final int first = (int) (k % n);
        if (window[first].equals(window[first == 0 ? window.length - 1 : first - 1])
            && Arrays.stream(window).allMatch(v -> v.compareTo(window[first]) >= 0)) {
          return Z.valueOf(k);
        }
        window[first] = seq.next();
      }
    });
  }
}
