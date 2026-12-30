package irvine.oeis.a058;

import irvine.math.z.Z;

/**
 * A058711 Triangle T(n,k) giving the number of loopless matroids of rank k on n labeled points (n &gt;= 1, 1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A058711 extends A058720 {

  /** Construct the sequence. */
  public A058711() {
    super(1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return count(n, k, false);
  }
}
