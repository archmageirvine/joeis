package irvine.oeis.a145;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145532 Number of numbers removed in each step of Eratosthenes's sieve for 5!.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A145532 extends FiniteSequence {

  private static List<Z> counts(final int limit) {
    final SieveDeletionSequence sieve = new SieveDeletionSequence(limit);
    final List<Z> counts = new ArrayList<>();
    Z t;
    while ((t = sieve.next()) != null) {
      counts.add(t);
    }
    return counts;
  }

  /**
   * Construct the sequence for a specified sieve.
   * @param limit largest included number
   */
  protected A145532(final int limit) {
    super(1, FINITE, counts(limit));
  }

  /** Construct the sequence. */
  public A145532() {
    this(120);
  }
}
