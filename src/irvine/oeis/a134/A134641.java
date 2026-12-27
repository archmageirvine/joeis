package irvine.oeis.a134;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A134641 Prime permutational numbers A134640.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A134641 extends FiniteSequence {

  /** Construct the sequence. */
  public A134641() {
    super(1, FINITE, new Z[0]);
    // The digit sum forces divisibility by b-1 for even bases b
    // and by (b-1)/2 for odd bases, excluding all bases beyond 3.
    final Fast prime = new Fast();
    for (int b = 2; b <= 3; ++b) {
      final Permutation perm = new Permutation(b);
      int[] p;
      while ((p = perm.next()) != null) {
        int n = 0;
        for (final int d : p) {
          n = b * n + d;
        }
        if (prime.isPrime(n)) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
