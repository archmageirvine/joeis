package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A209276 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+2)^n * x^n * A((n+2)*x)^n/n! * exp(-(n+2)*x*A((n+2)*x)).
 * @author Gregory Morse
 */
public class A209276 extends A193363 {

  /** Construct the sequence. */
  public A209276() {
    super(k -> Z.valueOf(k + 2), k -> Z.valueOf(k + 2), 1);
  }
}
