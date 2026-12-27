package irvine.oeis.a226;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A226277 Numbers m of the form u^v where u and v are digits in decimal representation of m.
 * @author Georg Fischer, Gregory Morse
 */
public class A226277 extends FiniteSequence {

  /** Construct the sequence. */
  public A226277() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> powers = new TreeSet<>();
    for (int u = 1; u < 10; ++u) {
      for (int v = 1; v < 10; ++v) {
        final Z power = Z.valueOf(u).pow(v);
        final String s = power.toString();
        if (s.indexOf('0' + u) >= 0 && s.indexOf('0' + v) >= 0) {
          powers.add(power);
        }
      }
    }
    for (final Z power : powers) {
      add(power);
    }
  }
}
