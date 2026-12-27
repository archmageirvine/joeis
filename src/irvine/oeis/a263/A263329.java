package irvine.oeis.a263;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a009.A009995;
import irvine.oeis.a262.A262557;

/**
 * A263329 Fixed points of permutations A263327 and A263328.
 * @author Georg Fischer, Gregory Morse
 */
public class A263329 extends FiniteSequence {

  // A263327 fixes zero and maps each numeric rank to the corresponding lexical rank.
  static int[] permutation() {
    final A262557 lexical = new A262557();
    final Map<Z, Integer> ranks = new HashMap<>();
    for (int k = 1; k <= lexical.size(); ++k) {
      ranks.put(lexical.next(), k);
    }
    final A009995 numeric = new A009995();
    final int[] p = new int[ranks.size() + 1];
    for (int k = 1; k < p.length; ++k) {
      p[k] = ranks.get(numeric.next());
    }
    return p;
  }

  /** Construct the sequence. */
  public A263329() {
    super(1, FINITE, new Z[0]);
    final int[] p = permutation();
    for (int k = 0; k < p.length; ++k) {
      if (p[k] == k) {
        add(Z.valueOf(k));
      }
    }
  }
}
