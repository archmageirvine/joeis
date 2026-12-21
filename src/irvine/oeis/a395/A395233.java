package irvine.oeis.a395;

import irvine.oeis.a394.A394320;

/**
 * A395233 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] (f(x)^k + f(-x)^k)/2 and f(x) = 1/(cos(x) + sqrt(3) * sin(x)).
 * @author Gregory Morse
 */
public class A395233 extends A394320 {

  /** Construct the sequence. */
  public A395233() {
    super(4, -1);
  }
}
