package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A108087 Array, read by antidiagonals, where A(n,k) = exp(-1)*Sum_{i&gt;=0} (i+k)^n/i!.
 * @author Gregory Morse
 */
public class A108087 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A108087() {
    super(0, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, n, i -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i)).multiply(Z.valueOf(k).pow(i)).multiply(Functions.BELL.z(Z.valueOf(n).subtract(i)))));
  }
}
