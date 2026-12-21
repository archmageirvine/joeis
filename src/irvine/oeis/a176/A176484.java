package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176484 Triangle t(n,m) read by rows: t(n,n)= 1, t(n,m) = (-1)^(n+m)*(m+1), 0&lt;=m&lt;n.
 * @author Gregory Morse
 */
public class A176484 extends LambdaTriangle {

  /** Construct the sequence. */
  public A176484() {
    super(0, (n, k) -> n.equals(k) ? Z.ONE : Z.valueOf(k + 1).multiply(((n + k) & 1) == 0 ? 1 : -1));
  }
}
