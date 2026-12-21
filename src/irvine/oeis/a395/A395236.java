package irvine.oeis.a395;

import irvine.oeis.a394.A394320;

/**
 * A395236 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = (2*n)! * [x^(2*n)] (f(x)^k + f(-x)^k)/2 and f(x) = 1/(cosh(x) - 2 * sinh(x)).
 * @author Gregory Morse
 */
public class A395236 extends A394320 {

  /** Construct the sequence. */
  public A395236() {
    super(3, 1);
  }
}
