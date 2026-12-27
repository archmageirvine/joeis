package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a193.A193435;

/**
 * A217145 exp( Sum_{n&gt;=1} x^n/n^4 )  =  Sum_{n&gt;=0} a(n)*x^n/n!^4.
 * @author Gregory Morse
 */
public class A217145 extends A193435 {

  /** Construct the sequence. */
  public A217145() {
    super(n -> new Q(Z.ONE, Z.valueOf(n).pow(4)), n -> Functions.FACTORIAL.z(n).pow(4));
  }
}
