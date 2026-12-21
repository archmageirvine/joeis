package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A196842 Table of the elementary symmetric functions a_k(1,2,4,5,...,n+1).
 * @author Gregory Morse
 */
public class A196842 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A196842() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(n).equals(Z.ONE) && Z.valueOf(k).equals(Z.ONE)) ? Z.ONE : Integers.SINGLETON.sum(0, k,
        m -> Z.valueOf(-3).pow(m).multiply(Functions.STIRLING1.z(Z.valueOf(n).add(2), Z.valueOf(n).add(2)
        .subtract(k).add(m)).abs())));
  }
}
