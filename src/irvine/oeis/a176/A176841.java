package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A176841 a(n) is the number of iterations of f(n) = n-phi(tau(n)) needed to reach 1.
 * @author Gregory Morse
 */
public class A176841 extends CachedSequence {

  /** Construct the sequence. */
  public A176841() {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(n.subtract(Functions.PHI.z(Functions.SIGMA0.z(n)))).add(1));
  }
}
