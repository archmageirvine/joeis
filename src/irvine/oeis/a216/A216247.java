package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A216247 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(n^2*x^2)^n/n! * exp(-n*x*A(n^2*x^2)).
 * @author Gregory Morse
 */
public class A216247 extends A193363 {

  /** Construct the sequence. */
  public A216247() {
    super(Z::valueOf, k -> Z.valueOf(k).square(), 2);
  }
}
