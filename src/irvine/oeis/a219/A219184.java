package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A219184 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^(2*n) * x^n * A(x)^n / n! * exp(-n^2*x*A(x)).
 * @author Gregory Morse
 */
public class A219184 extends A193363 {

  /** Construct the sequence. */
  public A219184() {
    super(k -> Z.valueOf(k).square(), k -> Z.ONE, 1);
  }
}
