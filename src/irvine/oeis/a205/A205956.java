package irvine.oeis.a205;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A205956 Distinct primes occurring as not necessarily consecutive subsequences in decimal representation of 39467139.
 * @author Georg Fischer, Gregory Morse
 */
public class A205956 extends FiniteSequence {

  /** Construct the sequence. */
  public A205956() {
    super(1, FINITE, new Z[0]);
    final String s = "39467139";
    final TreeSet<Z> primes = new TreeSet<>();
    for (int mask = 1; mask < 1 << s.length(); ++mask) {
      int n = 0;
      for (int k = 0; k < s.length(); ++k) {
        if ((mask & (1 << k)) != 0) {
          n = 10 * n + s.charAt(k) - '0';
        }
      }
      if (Z.valueOf(n).isProbablePrime()) {
        primes.add(Z.valueOf(n));
      }
    }
    for (final Z p : primes) {
      add(p);
    }
  }
}
