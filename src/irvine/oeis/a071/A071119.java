package irvine.oeis.a071;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A071119 Palindromic primes in which deleting the outside pair of digits yields a prime at every stage until finally a single-digit prime is obtained.
 * @author Georg Fischer, Gregory Morse
 */
public class A071119 extends FiniteSequence {

  /** Construct the sequence. */
  public A071119() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> queue = new TreeSet<>();
    for (int d = 2; d < 10; ++d) {
      if (Z.valueOf(d).isProbablePrime()) {
        queue.add(Z.valueOf(d));
      }
    }
    while (!queue.isEmpty()) {
      final Z p = queue.pollFirst();
      add(p);
      for (int d = 1; d < 10; d += 2) {
        final Z n = new Z(d + p.toString() + d);
        if (n.isProbablePrime()) {
          queue.add(n);
        }
      }
    }
  }
}
