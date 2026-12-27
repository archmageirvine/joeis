package irvine.oeis.a352;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A352952 a(1) = 3; a(2) = 5; a(n+1) = a(n) + b(n), where b(n) = max {a(n-1)+-1, a(n-2)+-1, a(n-3)+-1, ..., a(1)+-1} such that a(n) + b(n) is a prime.
 * @author Georg Fischer, Gregory Morse
 */
public class A352952 extends FiniteSequence {

  /** Construct the sequence. */
  public A352952() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    add(Z.THREE);
    add(Z.FIVE);
    while (true) {
      final long last = a(size()).longValueExact();
      int k = size() - 1;
      while (k > 0) {
        final long sum = last + a(k).longValueExact();
        if (prime.isPrime(sum + 1)) {
          add(Z.valueOf(sum + 1));
          break;
        }
        if (prime.isPrime(sum - 1)) {
          add(Z.valueOf(sum - 1));
          break;
        }
        --k;
      }
      if (k == 0) {
        break;
      }
    }
  }
}
