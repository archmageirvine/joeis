package irvine.oeis.a142;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A142589 Square array T(n,m) = Product_{i=0..m} (1+n*i) read by antidiagonals.
 * @author Gregory Morse
 */
public class A142589 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A142589() {
    super(0, 0, 0, 1, (n, k) ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Integers.SINGLETON.product(0, n, i -> Z.valueOf(k)
        .multiply(i).add(1)));
  }
}
