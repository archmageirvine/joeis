package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A219342 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(n^3*x)^n/n! * exp(-n*x*A(n^3*x)).
 * @author Gregory Morse
 */
public class A219342 extends A193363 {

  /** Construct the sequence. */
  public A219342() {
    super(Z::valueOf, k -> Z.valueOf(k).pow(3), 1);
  }
}
