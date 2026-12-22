package irvine.oeis.a246;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A246071 Number of endofunctions f on [2n] satisfying f^n(i) = i for all i in [n].
 * @author Gregory Morse
 */
public class A246071 extends LambdaSequence {

  /** Construct the sequence. */
  public A246071() {
    super(0, n -> EndofunctionPowerPairs.fixesSubset(Math.toIntExact(2 * n), Math.toIntExact(n),
            Math.toIntExact(n), false));
  }
}
