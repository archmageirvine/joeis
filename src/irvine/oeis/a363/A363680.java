package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A363680 Number of iterations of phi(x) at n needed to reach a cube.
 * @author Gregory Morse
 */
public class A363680 extends CachedSequence {

  /** Construct the sequence. */
  public A363680() {
    super(1, (self, n) -> Predicates.CUBE.is(n) ? Z.ZERO : self.a(Functions.PHI.z(n)).add(1));
  }
}
