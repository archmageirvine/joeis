package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A099594 Array read by antidiagonals: poly-Bernoulli numbers B(-k,n).
 * @author Gregory Morse
 */
public class A099594 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A099594() {
    super(0, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(0, n, j -> Z.NEG_ONE.pow(Z.valueOf(j).add(n)).multiply(Z.ONE.add(j).pow(k))
        .multiply(Functions.FACTORIAL.z(j)).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j)))));
  }
}
