package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A221412 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+3)^n * x^n * A(n*x)^n/n! * exp(-(n+3)*x*A(n*x)).
 * @author Gregory Morse
 */
public class A221412 extends A193363 {

  /** Construct the sequence. */
  public A221412() {
    super(k -> Z.valueOf(k + 3), Z::valueOf, 1);
  }
}
