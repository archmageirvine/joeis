package irvine.oeis.a241;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A241015 Number of pairs of endofunctions f, g on [n] satisfying g(g(g(f(i)))) = f(i) for all i in [n].
 * @author Gregory Morse
 */
public class A241015 extends LambdaSequence {

  /** Construct the sequence. */
  public A241015() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 3));
  }
}
