package irvine.oeis.a298;

import java.util.List;
import java.util.TreeSet;

import irvine.math.set.Permutation;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A298808 Growth series for group with presentation &lt; S, T : S^2 = T^3 = (S*T)^4 = 1 &gt;.
 * @author Georg Fischer, Gregory Morse
 */
public class A298808 extends FiniteSequence {

  A298808(final int n) {
    super(0, FINITE, new Z[0]);
    // Realize the two spherical triangle groups as S4 and A5.
    final Permutation<Integer> s = n == 4 ? Permutation.create(4, 2, 3, 1) : Permutation.create(4, 5, 3, 1, 2);
    final Permutation<Integer> t = n == 4 ? Permutation.create(2, 3, 1, 4) : Permutation.create(2, 3, 1, 4, 5);
    final List<Permutation<Integer>> generators = List.of(s, t, t.inverse());
    final TreeSet<Permutation<Integer>> seen = new TreeSet<>();
    TreeSet<Permutation<Integer>> layer = new TreeSet<>();
    layer.add(Permutation.identity(n));
    while (!layer.isEmpty()) {
      add(Z.valueOf(layer.size()));
      seen.addAll(layer);
      final TreeSet<Permutation<Integer>> next = new TreeSet<>();
      for (final Permutation<Integer> p : layer) {
        for (final Permutation<Integer> g : generators) {
          final Permutation<Integer> q = p.compose(g);
          if (!seen.contains(q)) {
            next.add(q);
          }
        }
      }
      layer = next;
    }
  }

  /** Construct the sequence. */
  public A298808() {
    this(4);
  }
}
