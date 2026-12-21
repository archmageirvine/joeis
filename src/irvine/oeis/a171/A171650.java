package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A171650 Triangle T, read by rows : T(n,k) = A007318(n,k)*A026641(n-k).
 * @author Gregory Morse
 */
public class A171650 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A171650() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))
        .multiply(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(), j -> Z.NEG_ONE
        .pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(j), Z.valueOf(j))))));
  }
}
