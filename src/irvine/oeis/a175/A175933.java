package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A175933 Number of ways of writing n=p+k with p a prime number and k a primorial number.
 * @author Gregory Morse
 */
public class A175933 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A175933() {
    super(1, n -> n, k -> Functions.PRIMORIAL_COUNT.z(k),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 1, false,
      null);
  }
}
