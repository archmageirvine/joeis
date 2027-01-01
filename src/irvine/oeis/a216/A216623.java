package irvine.oeis.a216;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A216623 Triangle read by rows, n&gt;=1, 1&lt;=k&lt;=n, T(n,k) = Sum_{c|n,d|k} phi(lcm(c,d)).
 * @author Gregory Morse
 */
public class A216623 extends LambdaTriangle {

  /** Construct the sequence. */
  public A216623() {
    super(1, 1, 1, A216622::sum);
  }
}
