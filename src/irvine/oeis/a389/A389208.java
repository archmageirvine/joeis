package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389208
 * @author Gregory Morse
 */
public class A389208 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389208() {
    super(1, new A228058(), n -> n.subtract(Functions.CORE.z(n)));
  }
}
