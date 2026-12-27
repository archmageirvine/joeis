package irvine.oeis.a165;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A165802 Primes p with f(p), f(f(p)), ... all prime, where f(n) = (n-1)/2. Stop when f(...f(p)...) is less than 4.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165802 extends FiniteSequence {

  /**
   * Construct the sequence by following the inverse prime chains.
   * @param delta amount to add after doubling
   * @param composite include the first composite in each chain
   */
  protected A165802(final long delta, final boolean composite) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> terms = new TreeSet<>();
    for (Z p : new Z[] {Z.TWO, Z.THREE}) {
      while (p.isPrime()) {
        terms.add(p);
        p = p.multiply2().add(delta);
      }
      if (composite) {
        terms.add(p);
      }
    }
    for (final Z t : terms) {
      add(t);
    }
  }

  /** Construct the sequence. */
  public A165802() {
    this(1, false);
  }
}
