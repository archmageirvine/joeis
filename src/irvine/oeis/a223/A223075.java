package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A223075 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A((2*n-1)*x)^n/n! * exp(-n*x*A((2*n-1)*x)).
 * @author Gregory Morse
 */
public class A223075 extends A193363 {

  /** Construct the sequence. */
  public A223075() {
    super(Z::valueOf, k -> Z.valueOf(2L * k - 1), 1);
  }
}
