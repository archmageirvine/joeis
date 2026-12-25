package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.WeightedMatchingSequence;

/**
 * A356484 a(n) is the hafnian of a symmetric Toeplitz matrix M(2*n) whose first row consists of prime(2*n), prime(2*n-1), ..., prime(1).
 * @author Gregory Morse
 */
public class A356484 extends WeightedMatchingSequence {

  /** Construct the sequence. */
  public A356484() {
    super(0);
  }

  @Override
  protected Z weight(final int size, final int i, final int j) {
    return Functions.PRIME.z(size - j + i);
  }
}
