package irvine.oeis.a125;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A125230 Triangle T(n,k) (0&lt;=k&lt;=n) read by rows in which column k contains the binomial transform of the sequence of k 0's, (k+1) 1's, followed by 0's.
 * sequence of k 0's, (k+1) 1's, followed by 0's.
 * @author Gregory Morse
 */
public class A125230 extends LambdaTriangle {

  /** Construct the sequence. */
  public A125230() {
    super(0, (n, k) -> Integers.SINGLETON.sum(k, Math.min(2L * k, n), j -> Binomial.binomial(n, j)));
  }
}
