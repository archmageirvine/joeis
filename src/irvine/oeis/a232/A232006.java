package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A232006 Triangular array read by rows: T(n, k) is the number of simple labeled graphs on vertex set {1,2,...,n} with exactly k components (all of which are trees) such that the labels {1,2,...,k} are all in distinct components (trees), n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A232006 extends LambdaTriangle {

  /** Construct the sequence. */
  public A232006() {
    super(0, (n, k) -> k.equals(n) ? Z.ONE : Z.valueOf(n).pow(n - k - 1).multiply(k));
  }
}
