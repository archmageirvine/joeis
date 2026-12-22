package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245985 Number of pairs of endofunctions f, g on [n] satisfying g^8(f(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245985 extends LambdaSequence {

  /** Construct the sequence. */
  public A245985() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 8));
  }
}
