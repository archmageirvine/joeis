package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A373341 Array read by ascending antidiagonals: A(n,k) is the number of acyclic de Bruijn sequences of order k and alphabet of size n, with k &gt; 0.
 * @author Gregory Morse
 */
public class A373341 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A373341() {
    super(1, 1, 1, 1, (n, k) -> Functions.FACTORIAL.z(n).pow(Z.valueOf(n).pow(Z.valueOf(k).subtract(1))));
  }
}
