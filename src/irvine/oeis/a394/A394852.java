package irvine.oeis.a394;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A394852 Triangle read by rows: Expansion of the e.g.f. 1/( 1 + (1+y)*LambertW(-x) ).
 * @author Gregory Morse
 */
public class A394852 extends LambdaTriangle {

  /** Construct the sequence. */
  public A394852() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Integers.SINGLETON.sum(Math.max(1, k), n, j ->
      Functions.BINOMIAL.z(j, k).multiply(j).multiply(Functions.FALLING_FACTORIAL.z(n - 1, j - 1)).multiply(Z.valueOf(n).pow(n - j))));
  }
}
