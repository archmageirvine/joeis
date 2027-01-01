package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A379259 a(n) is the number of iterations that n requires to reach a 3-smooth number under the map x -&gt; phi(x).
 * @author Gregory Morse
 */
public class A379259 extends CachedSequence {

  /** Construct the sequence. */
  public A379259() {
    super(1, (self, n) -> n.isOne() || Functions.GPF.l(n) <= 3 ? Z.ZERO : self.a(Functions.PHI.z(n)).add(1));
  }
}
