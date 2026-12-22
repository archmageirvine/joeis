package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245988 Number of pairs of endofunctions f, g on [n] satisfying g^n(f(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245988 extends LambdaSequence {

  /** Construct the sequence. */
  public A245988() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
