package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245917 Number of pairs of endofunctions f, g on [n] satisfying f(g^8(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245917 extends LambdaSequence {

  /** Construct the sequence. */
  public A245917() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), 8));
  }
}
