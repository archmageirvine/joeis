package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245911 Number of pairs of endofunctions f, g on [n] satisfying f(g^n(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245911 extends LambdaSequence {

  /** Construct the sequence. */
  public A245911() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
