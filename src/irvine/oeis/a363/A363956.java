package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A363956 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that is a multiple of prime(omega(a(n-1))).
 * @author Gregory Morse
 */
public class A363956 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A363956() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.PRIME.z(Functions.OMEGA.i(j)));
  }
}
