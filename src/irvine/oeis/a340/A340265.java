package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A340265 a(n) = n + 1 - a(phi(n)).
 * @author Gregory Morse
 */
public class A340265 extends CachedSequence {

  /** Construct the sequence. */
  public A340265() {
    super(1, (self, n) -> n.isOne() ? Z.ONE : n.add(1).subtract(self.a(Functions.PHI.z(n))));
  }
}
