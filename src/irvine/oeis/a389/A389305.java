package irvine.oeis.a389;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A389305 Numbers that can terminate in 3 by successively dividing a contiguous substring of digits by 2 but cannot terminate in 1.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A389305 extends FiniteSequence {

  /** Construct the sequence. */
  public A389305() {
    super(1, FINITE, new int[0]);
    final A389140 min = new A389140();
    final TreeSet<Z> pending = new TreeSet<>();
    pending.add(Z.THREE);
    // Doubling a substring increases the number. If it can reach 1, so can all its predecessors.
    while (!pending.isEmpty()) {
      final Z n = pending.pollFirst();
      if (min.a(n).equals(Z.THREE)) {
        add(n);
        pending.addAll(A389140.moves(n, true));
      }
    }
  }
}
