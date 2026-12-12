package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.HexagonalPrimeNeighbors;
import irvine.oeis.a000.A000040;

/**
 * A354947 Number of primes adjacent to prime(n) in a hexagonal spiral of positive integers.
 * @author Gregory Morse
 */
public class A354947 extends A000040 {

  @Override
  public Z next() {
    return Z.valueOf(HexagonalPrimeNeighbors.count(super.next().longValueExact() - 1, 1, 1));
  }
}
