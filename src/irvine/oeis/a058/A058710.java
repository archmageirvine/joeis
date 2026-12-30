package irvine.oeis.a058;

import irvine.math.z.Z;

/**
 * A058710 Triangle T(n,k) giving number of loopless matroids of rank k on n labeled points (n &gt;= 0, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A058710 extends A058720 {

  /** Construct the sequence. */
  public A058710() {
    super(0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return count(n, k, false);
  }
}
