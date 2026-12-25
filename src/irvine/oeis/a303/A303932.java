package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303932 Number of ways to write 2*n as p + 2^k + 3^m, where p is a prime with 11 a quadratic residue modulo p, and k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A303932 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303932() {
    super(1, n -> 2 * n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(3).pow(k), n -> 1, 1, false,
      null, false, p -> p == 2 || Functions.JACOBI.i(11, p) == 1);
  }
}
