package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A175940 Number of ways of writing n=p+f with p a prime and f a factorial.
 * @author Gregory Morse
 */
public class A175940 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A175940() {
    super(1, n -> n, k -> Functions.FACTORIAL.z(k + 1L),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 1, false,
      null);
  }
}
