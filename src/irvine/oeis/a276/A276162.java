package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A276162 Square array read by antidiagonals: T(n,k) = Product_{i = 1..k} gcd(n, i).
 * @author Gregory Morse
 */
public class A276162 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A276162() {
    super(1, 1, 1, 1, (n, k) -> Integers.SINGLETON.product(2, k, i -> Functions.GCD.z(Z.valueOf(n), Z.valueOf(i))));
  }
}
