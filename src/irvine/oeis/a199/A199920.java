package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A199920 Number of ways to write n = p+k with p, p+6, 6k-1 and 6k+1 all prime.
 * @author Gregory Morse
 */
public class A199920 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A199920() {
    super(1, n -> n, k -> Z.valueOf(k + 1L),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 1, false,
      k -> Z.valueOf(6L * k - 1).isProbablePrime() && Z.valueOf(6L * k + 1).isProbablePrime(), false, p -> Z.valueOf(p + 6L).isProbablePrime());
  }
}
