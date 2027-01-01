package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A176839 The number of iterations to reach 1 under the map x -&gt; x-tau(phi(x)), starting at n.
 * @author Gregory Morse
 */
public class A176839 extends CachedSequence {

  /** Construct the sequence. */
  public A176839() {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(n.subtract(Functions.SIGMA0.z(Functions.PHI.z(n)))).add(1));
  }
}
