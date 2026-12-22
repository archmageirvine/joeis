package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245913 Number of pairs of endofunctions f, g on [n] satisfying f(g^4(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245913 extends LambdaSequence {

  /** Construct the sequence. */
  public A245913() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), 4));
  }
}
