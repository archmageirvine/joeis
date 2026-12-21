package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A223076 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(2*n*x)^n/n! * exp(-n*x*A(2*n*x)).
 * @author Gregory Morse
 */
public class A223076 extends A193363 {

  /** Construct the sequence. */
  public A223076() {
    super(Z::valueOf, k -> Z.valueOf(2L * k), 1);
  }
}
