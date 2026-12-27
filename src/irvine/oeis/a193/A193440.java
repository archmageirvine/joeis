package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A193440 exp( Sum_{n&gt;=1} x^n/G(n) ) = Sum_{n&gt;=0} a(n)*x^n/G(n), where G(n) = Product_{k=0..n} k! = BarnesG(n+2), (see A000178).
 * @author Gregory Morse
 */
public class A193440 extends A193435 {

  /** Construct the sequence. */
  public A193440() {
    super(n -> new Q(Z.ONE, Functions.SUPERFACTORIAL.z(n)), n -> Functions.SUPERFACTORIAL.z(n));
  }
}
