package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSum;

/**
 * A308027 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n * (1 + n*x - A(x))^(n+1), where A(0) = 0.
 * @author Gregory Morse
 */
public class A308027 extends ImplicitPowerSum {

  /** Construct the sequence. */
  public A308027() {
    super(Form.RAISED, (k, n) -> n == 0 ? Z.ONE : (n == 1 ? Z.valueOf(k) : Z.ZERO), k -> Z.ONE);
  }
}
