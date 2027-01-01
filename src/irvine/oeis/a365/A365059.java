package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A365059 a(1) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that is a multiple of A008472(a(n-1)), the sum of the distinct primes dividing a(n-1).
 * @author Gregory Morse
 */
public class A365059 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A365059() {
    super(0);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return j.isOne() ? Z.TWO : multiple(Functions.SOPF.z(j));
  }
}
