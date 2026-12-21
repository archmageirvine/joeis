package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A221413 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+4)^n * x^n * A(n*x)^n/n! * exp(-(n+4)*x*A(n*x)).
 * @author Gregory Morse
 */
public class A221413 extends A193363 {

  /** Construct the sequence. */
  public A221413() {
    super(k -> Z.valueOf(k + 4), Z::valueOf, 1);
  }
}
