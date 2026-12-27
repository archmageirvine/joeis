package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A395021 Triangle read by rows: T(n, k) = (n! / k!) * [x^n] ( (2*sinh(x/2))^k * (exp(x/2))^(k mod 2) ).
 * @author Gregory Morse
 */
public class A395021 extends LambdaTriangle {

  /** Construct the sequence. */
  public A395021() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(k, j)
      .multiply(Z.valueOf(j - k / 2).pow(n)).multiply(((k - j) & 1) == 0 ? 1 : -1)).divide(Functions.FACTORIAL.z(k)));
  }
}
