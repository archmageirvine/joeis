package irvine.oeis.a227;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A227007 Numbers k such that k-1 is squarefree and every prime divisor of k-1 is in the sequence.
 * @author Georg Fischer, Gregory Morse
 */
public class A227007 extends FiniteSequence {

  /** Construct the sequence. */
  public A227007() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> products = new TreeSet<>();
    products.add(Z.ONE);
    final TreeSet<Z> pending = new TreeSet<>(products);
    while (!pending.isEmpty()) {
      final Z n = pending.pollFirst().add(1);
      add(n);
      if (n.isProbablePrime()) {
        // Adjoin the new prime at most once to each existing product.
        for (final Z m : products) {
          pending.add(m.multiply(n));
        }
        products.addAll(pending);
      }
    }
  }
}
