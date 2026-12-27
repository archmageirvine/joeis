package irvine.oeis.a086;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086321 Primes produced by repeated application of the formula p -&gt; (6p +- 5) starting at the prime 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086321 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param multiplier prime multiplier
   * @param delta amount to add and subtract
   */
  protected A086321(final long multiplier, final long delta) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> pending = new TreeSet<>();
    pending.add(Z.TWO);
    while (!pending.isEmpty()) {
      final Z p = pending.pollFirst();
      add(p);
      final Z t = p.multiply(multiplier);
      if (t.subtract(delta).isPrime()) {
        pending.add(t.subtract(delta));
      }
      if (t.add(delta).isPrime()) {
        pending.add(t.add(delta));
      }
    }
  }

  /** Construct the sequence. */
  public A086321() {
    this(6, 5);
  }
}
