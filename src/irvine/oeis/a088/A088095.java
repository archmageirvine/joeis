package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A088095 a(1) = 1, a(n) = smallest number == 1 mod (a(n-1)) and &gt; 1 such that every concatenation (n&gt;1) is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A088095 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param start starting value
   * @param primes return the concatenated primes instead of the suffixes
   */
  protected A088095(final int start, final boolean primes) {
    super(1, FINITE, new Z[0]);
    Z term = Z.valueOf(start);
    Z prefix = term;
    if (!primes || start > 1) {
      add(term);
    }
    // Stop when every possible suffix is 1 mod 3 and the prefix is 2 mod 3.
    while (term.mod(3) != 0 || prefix.mod(3) != 2) {
      Z suffix = Z.ONE;
      Z next;
      do {
        suffix = suffix.add(term);
        next = new Z(prefix.toString() + suffix);
      } while (!next.isProbablePrime());
      prefix = next;
      term = suffix;
      add(primes ? prefix : term);
    }
  }

  /** Construct the sequence. */
  public A088095() {
    this(1, false);
  }
}
