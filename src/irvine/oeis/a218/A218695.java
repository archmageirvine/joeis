package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A218695 Square array A(h,k) = (2^h-1)*A(h,k-1) + Sum_{i=1..h-1} binomial(h,h-i)*2^i*A(i,k-1), with A(1,k) = A(h,1) = 1; read by antidiagonals.
 * @author Gregory Morse
 */
public class A218695 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A218695() {
    super(1, 1, 1, 1, (m, n) -> Integers.SINGLETON.sum(0, m, k -> Z.NEG_ONE.pow(Z.valueOf(m).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(m), Z.valueOf(k))).multiply(Z.ONE.shiftLeft(k).subtract(1).pow(n))));
  }
}
