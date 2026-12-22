package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A381682 Triangle read by rows: T(n,k) = number of collections of up to k+1 disjoint subsets of [n] covering [n], with [0]={}, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A381682 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A381682() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Integers.SINGLETON.sum(1, k,
        j -> Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j))).multiply(2)
        .add(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k).add(1))));
  }
}
