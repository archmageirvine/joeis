package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245959 Number of endofunctions f on [2n] satisfying f^3(i) = i for all i in [n].
 * @author Gregory Morse
 */
public class A245959 extends LambdaSequence {

  /** Construct the sequence. */
  public A245959() {
    super(0, n -> EndofunctionPowerPairs.fixesSubset(Math.toIntExact(2 * n), 3, Math.toIntExact(n),
            false));
  }
}
