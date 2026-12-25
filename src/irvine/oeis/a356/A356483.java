package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.WeightedMatchingSequence;

/**
 * A356483 a(n) is the hafnian of a symmetric Toeplitz matrix M(2*n) whose first row consists of prime(1), prime(2), ..., prime(2*n).
 * @author Gregory Morse
 */
public class A356483 extends WeightedMatchingSequence {

  /** Construct the sequence. */
  public A356483() {
    super(0);
  }

  @Override
  protected Z weight(final int size, final int i, final int j) {
    return Functions.PRIME.z(j - i + 1);
  }
}
