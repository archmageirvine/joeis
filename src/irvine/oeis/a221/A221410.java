package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A221410 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+1)^n * x^n * A(n*x)^n/n! * exp(-(n+1)*x*A(n*x)).
 * @author Gregory Morse
 */
public class A221410 extends A193363 {

  /** Construct the sequence. */
  public A221410() {
    super(k -> Z.valueOf(k + 1), Z::valueOf, 1);
  }
}
