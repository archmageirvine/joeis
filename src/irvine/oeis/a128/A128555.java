package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A128555 a(n) = the smallest positive multiple of d(n) that does not occur earlier in the sequence, where d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A128555 extends LeastUnusedMultipleSequence {

  private long mN = 0;

  /** Construct the sequence. */
  public A128555() {
    super(0);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.TAU.z(++mN));
  }
}
