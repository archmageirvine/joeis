package irvine.oeis.a100;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A100552 Single-digit primes, followed recursively by 2k-digit primes obtained by concatenation of pairs of distinct k-digit primes of the sequence.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A100552 extends FiniteSequence {

  /** Construct the sequence. */
  public A100552() {
    super(1, FINITE, new Z[0]);
    ArrayList<Z> primes = new ArrayList<>();
    for (int k = 2; k < 10; ++k) {
      if (Z.valueOf(k).isPrime()) {
        primes.add(Z.valueOf(k));
      }
    }
    Z power = Z.TEN;
    while (!primes.isEmpty()) {
      final ArrayList<Z> next = new ArrayList<>();
      for (final Z p : primes) {
        add(p);
        for (final Z q : primes) {
          if (!p.equals(q)) {
            final Z r = p.multiply(power).add(q);
            if (r.isPrime()) {
              next.add(r);
            }
          }
        }
      }
      primes = next;
      power = power.square();
    }
  }
}
