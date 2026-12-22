package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368175 Square array read by ascending antidiagonals: T(n,k) = Sum_{i=ceiling((k-n)/2)..floor((k+n-1)/2)} binomial(k,i), with n &gt;= 1, k &gt;= 0.
 * @author Gregory Morse
 */
public class A368175 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368175() {
    super(1, 1, 0, 1, (n, k) ->
      (Z.valueOf(n)
        .compareTo(Z.valueOf(k)) > 0) ? Z.ONE.shiftLeft(k) : Integers.SINGLETON.sum(new Q(Z.valueOf(k)
        .subtract(n), 2).ceiling().longValueExact(), new Q(Z.valueOf(k).add(n).subtract(1),
        2).floor().longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i))));
  }
}
