package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A193436 exp( Sum_{n&gt;=1} x^n/n^3 )  =  Sum_{n&gt;=0} a(n)*x^n/n!^3.
 * @author Gregory Morse
 */
public class A193436 extends A193435 {

  /** Construct the sequence. */
  public A193436() {
    super(n -> new Q(Z.ONE, Z.valueOf(n).pow(3)), n -> Functions.FACTORIAL.z(n).pow(3));
  }
}
