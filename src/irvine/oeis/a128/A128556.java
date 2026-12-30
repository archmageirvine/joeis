package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A128556 a(1)=1. a(n) = the smallest positive multiple of d(a(n-1)) that does not occur earlier in the sequence, where d(m) is the number of positive divisors of m.
 * @author Gregory Morse
 */
public class A128556 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A128556() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.TAU.z(j));
  }
}
