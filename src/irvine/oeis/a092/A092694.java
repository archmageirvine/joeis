package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A092694 Product of iterated phi(n).
 * @author Gregory Morse
 */
public class A092694 extends CachedSequence {

  /** Construct the sequence. */
  public A092694() {
    super(1, (self, n) -> n.isOne() ? Z.ONE : Functions.PHI.z(n).multiply(self.a(Functions.PHI.z(n))));
  }
}
