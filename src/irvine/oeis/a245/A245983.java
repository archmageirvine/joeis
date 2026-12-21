package irvine.oeis.a245;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A245983 Number of pairs of endofunctions f, g on [n] satisfying g^6(f(i)) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A245983 extends LambdaSequence {

  /** Construct the sequence. */
  public A245983() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 6));
  }
}
