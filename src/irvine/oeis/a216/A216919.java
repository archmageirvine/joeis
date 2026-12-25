package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A216919 The Gauss factorial N_n! for N &gt;= 0, n &gt;= 1, square array read by antidiagonals.
 * @author Gregory Morse
 */
public class A216919 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A216919() {
    super(1, 0, 1, 1, (m, n) -> Integers.SINGLETON.product(2, m, k -> Functions.GCD.z(Z.valueOf(k), Z.valueOf(n)).equals(Z.ONE) ? Z.valueOf(k) : Z.ONE));
  }
}
