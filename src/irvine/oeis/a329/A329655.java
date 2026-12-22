package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A329655 Square array read by antidiagonals: T(n,k) is the number of relations between set A with n elements and set B with k elements that are both right unique and left unique.
 * @author Gregory Morse
 */
public class A329655 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A329655() {
    super(1, 1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(1, k, j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))).multiply(Functions.FACTORIAL.z(j))));
  }
}
