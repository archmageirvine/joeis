package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A334957 Triangular array read by rows.  T(n,k) is the number of labeled digraphs on n nodes with exactly k self loops, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A334957 extends LambdaTriangle {

  /** Construct the sequence. */
  public A334957() {
    super(0, (n, k) -> Binomial.binomial(n, k).shiftLeft((long) n * (n - 1)));
  }
}
