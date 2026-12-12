package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.HexagonalPrimeNeighbors;
import irvine.oeis.LambdaSequence;

/**
 * A345654 Numbers with five neighboring primes on the hexagonal spiral board of odd numbers.
 * @author Gregory Morse
 */
public class A345654 extends FilterSequence {

  /** Construct the sequence. */
  public A345654() {
    super(new LambdaSequence(1, n -> Z.valueOf(n).multiply2().subtract(1)),
      v -> HexagonalPrimeNeighbors.count(v.longValueExact() / 2, 1, 2) == 5);
  }
}
