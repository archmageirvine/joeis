package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245918 Number of pairs of endofunctions f, g on [n] satisfying f(g^9(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245918 extends LambdaSequence {

  /** Construct the sequence. */
  public A245918() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), 9));
  }
}
