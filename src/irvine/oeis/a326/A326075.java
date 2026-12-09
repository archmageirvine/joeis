package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.oeis.a253.A253557;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A326075 Difference between the number of prime divisors in a nonstandard factorization process based on the sieve of Eratosthenes vs. their number in the ordinary factorization of n (when counted with multiplicity): a(n) = A253557(n) - A001222(n).
 * of Eratosthenes vs. their number in the ordinary factorization of n (when counted with multiplicity): a(n) =
 * A253557(n) - A001222(n).
 * @author Gregory Morse
 */
public class A326075 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A326075() {
    super(1, new A253557(), (n, v) -> v.subtract(Functions.BIG_OMEGA.l(n)));
  }
}
