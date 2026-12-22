package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A344639 Array read by ascending antidiagonals: A(n, k) is the number of (n, k)-poly-Cauchy permutations.
 * @author Gregory Morse
 */
public class A344639 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A344639() {
    super(0, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(0, n, m -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(m)).abs()
        .multiply(Z.valueOf(m).add(1).pow(k))));
  }
}
