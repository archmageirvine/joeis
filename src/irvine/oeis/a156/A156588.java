package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156588 A triangle of q factorial type based on Stirling first polynomials: t(n,k)=If[m == 0, n!, Product[Sum[(-1)^(i + k)*StirlingS1[k - 1, i]*(m + 1)^i, {i, 0, k - 1}], {k, 1, n}]].
 * @author Gregory Morse
 */
public class A156588 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156588() {
    super(0, (n, k) -> k.equals(n)
      ? Functions.FACTORIAL.z(k)
      : A156586.product(k, n - k + 1).multiply((k & 1) == 0 ? 1 : -1));
  }
}
