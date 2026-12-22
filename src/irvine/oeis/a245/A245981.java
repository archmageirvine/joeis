package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245981 Number of pairs of endofunctions f, g on [n] satisfying g^4(f(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245981 extends LambdaSequence {

  /** Construct the sequence. */
  public A245981() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 4));
  }
}
