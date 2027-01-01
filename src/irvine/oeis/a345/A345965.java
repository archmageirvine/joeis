package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A345965 a(1) = 1; for n&gt;1, a(n) = phi(n) + a(n/p) where p is the least prime divisor of n.
 * @author Gregory Morse
 */
public class A345965 extends CachedSequence {

  /** Construct the sequence. */
  public A345965() {
    super(1, (self, n) -> n.isOne() ? Z.ONE : Functions.PHI.z(n).add(self.a(n.divide(Functions.LPF.z(n)))));
  }
}
