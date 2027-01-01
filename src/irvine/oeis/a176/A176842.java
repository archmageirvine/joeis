package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A176842 The number of iterations of the map x -&gt; x - phi(bigomega(x)) needed to reach 1 starting at x=n.
 * @author Gregory Morse
 */
public class A176842 extends CachedSequence {

  /** Construct the sequence. */
  public A176842() {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(n.subtract(Functions.PHI.z(Functions.BIG_OMEGA.z(n)))).add(1));
  }
}
