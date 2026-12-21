package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A218672 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(n*x)^n/n! * exp(-n*x*A(n*x)).
 * @author Gregory Morse
 */
public class A218672 extends A193363 {

  /** Construct the sequence. */
  public A218672() {
    super(Z::valueOf, Z::valueOf, 1);
  }
}
