package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A353457 a(1) = 1, for n &gt; 1, a(n) = -Sum_{d|n, d&lt;n} a(A064989(n/d)) * a(d).
 * @author Gregory Morse
 */
public class A353457 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A353457() {
    super(1, (p, e) -> (Functions.PRIME_PI.l(p) & 1) == 0 ? Z.ONE : (e == 1 ? Z.NEG_ONE : Z.ZERO));
  }
}
