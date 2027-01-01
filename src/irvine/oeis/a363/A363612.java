package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A363612 Number of iterations of phi(x) at n needed to reach a square.
 * @author Gregory Morse
 */
public class A363612 extends CachedSequence {

  /** Construct the sequence. */
  public A363612() {
    super(1, (self, n) -> n.isSquare() ? Z.ZERO : self.a(Functions.PHI.z(n)).add(1));
  }
}
