package irvine.oeis.a202;

import java.util.ArrayDeque;
import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A202273 Positive integers m in increasing order determined by these rules: a(1) = 1, for n&gt;=1,  if m is in the sequence then also are numbers h such that sigma(h) = 3m.
 * @author Georg Fischer, Gregory Morse
 */
public class A202273 extends FiniteSequence {

  /** Construct the sequence. */
  public A202273() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> seen = new TreeSet<>();
    final ArrayDeque<Z> todo = new ArrayDeque<>();
    todo.add(Z.ONE);
    while (!todo.isEmpty()) {
      final Z m = todo.remove();
      if (seen.add(m)) {
        todo.addAll(InverseSigma.inverseSigma(m.multiply(3), 1));
      }
    }
    for (final Z n : seen) {
      add(n);
    }
  }
}
