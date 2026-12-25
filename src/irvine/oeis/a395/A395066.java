package irvine.oeis.a395;

import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A395066 Triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows, where T(n,k) = [x^k] Product_{j=0..n} (1 + j^4*x).
 * @author Gregory Morse
 */
public class A395066 extends PowerElementaryCoefficients {
  /** Construct the sequence. */
  public A395066() {
    super(4);
  }
}
