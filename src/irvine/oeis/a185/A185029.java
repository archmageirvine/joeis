package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.a193.A193363;

/**
 * A185029 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n * A(n^4*x)^n/n! * exp(-n*x*A(n^4*x)).
 * @author Gregory Morse
 */
public class A185029 extends A193363 {

  /** Construct the sequence. */
  public A185029() {
    super(Z::valueOf, k -> Z.valueOf(k).pow(4), 1);
  }
}
