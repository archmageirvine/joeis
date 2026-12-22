package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A112358 The following triangle is based on Pascal's triangle. The r-th term of the n-th row is sum of C(n,r) successive integers so that the sum of all the terms of the row is (2^n)*(2^n+1)/2, the 2^n -th triangular number. Sequence contains the triangle read by rows.
 * @author Gregory Morse
 */
public class A112358 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A112358() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : Functions.BINOMIAL.z(Integers.SINGLETON.sum(0, k,
        j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).add(1), Z.TWO)
        .subtract(Functions.BINOMIAL.z(Integers.SINGLETON.sum(0, Z.valueOf(k)
        .subtract(1).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).add(1),
        Z.TWO)));
  }
}
