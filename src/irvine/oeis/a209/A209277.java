package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A209277 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+3)^n * x^n * A((n+3)*x)^n/n! * exp(-(n+3)*x*A((n+3)*x)).
 * @author Gregory Morse
 */
public class A209277 extends A193363 {

  /** Construct the sequence. */
  public A209277() {
    super(k -> Z.valueOf(k + 3), k -> Z.valueOf(k + 3), 1);
  }
}
