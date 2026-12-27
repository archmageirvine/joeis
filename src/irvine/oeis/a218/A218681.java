package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A218681 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(n^2*x)^n/n! * exp(-n*x*A(n^2*x)).
 * @author Gregory Morse
 */
public class A218681 extends A193363 {

  /** Construct the sequence. */
  public A218681() {
    super(Z::valueOf, k -> Z.valueOf(k).square(), 1);
  }
}
