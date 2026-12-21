package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245982 Number of pairs of endofunctions f, g on [n] satisfying g^5(f(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245982 extends LambdaSequence {

  /** Construct the sequence. */
  public A245982() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 5));
  }
}
