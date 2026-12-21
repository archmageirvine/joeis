package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245912 Number of pairs of endofunctions f, g on [n] satisfying f(g^3(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245912 extends LambdaSequence {

  /** Construct the sequence. */
  public A245912() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), 3));
  }
}
