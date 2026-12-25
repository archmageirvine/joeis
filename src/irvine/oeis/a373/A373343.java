package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A373343 Array read by ascending antidiagonals: A(n,k) is the number of cyclic de Bruijn sequences of order k and alphabet of size n, with k &gt; 0.
 * @author Gregory Morse
 */
public class A373343 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A373343() {
    super(1, 1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(n).pow(Z.valueOf(n).pow(Z.valueOf(k).subtract(1))), Z.valueOf(n).pow(k)).toZ());
  }
}
