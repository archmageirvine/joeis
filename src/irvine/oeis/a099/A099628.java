package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A099628 Numbers m where m-th Catalan number A000108(m) = binomial(2m,m)/(m+1) is divisible by 2 but not by 4, i.e., where A048881(m) = 1.
 * @author Gregory Morse
 */
public class A099628 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A099628() {
    super(1, 0, 0, (n, k) -> Z.TWO.pow(Z.valueOf(n).add(1)).add(Z.ONE.shiftLeft(k)).subtract(1));
  }
}
