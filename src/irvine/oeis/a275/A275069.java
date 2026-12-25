package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A275069 Number A(n,k) of set partitions of [n] such that i-j is a multiple of k for all i,j belonging to the same block; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A275069 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A275069() {
    super(0, 0, 0, -1, (n, k) -> Integers.SINGLETON.product(0, Z.valueOf(k).subtract(1).longValueExact(), i -> Functions.BELL.z(new Q(Z.valueOf(n).add(i), k).floor())));
  }
}
