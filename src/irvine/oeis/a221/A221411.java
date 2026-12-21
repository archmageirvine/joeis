package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A221411 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+2)^n * x^n * A(n*x)^n/n! * exp(-(n+2)*x*A(n*x)).
 * @author Gregory Morse
 */
public class A221411 extends A193363 {

  /** Construct the sequence. */
  public A221411() {
    super(k -> Z.valueOf(k + 2), Z::valueOf, 1);
  }
}
