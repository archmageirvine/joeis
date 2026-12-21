package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A125250 Square array, read by antidiagonals, where A(1,1) = A(2,2) = 1, A(1,2) = A(2,1) = 0, A(n,k) = 0 if n &lt; 1 or k &lt; 1, otherwise A(n,k) = A(n-2,k-2) + A(n-1,k-2) + A(n-2,k-1) + A(n-1,k-1).
 * @author Gregory Morse
 */
public class A125250 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A125250() {
    super(1, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(new Q(Z.valueOf(n).add(1), 2).floor().longValueExact(), k,
        i -> Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(n).subtract(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(k).subtract(i)))));
  }
}
