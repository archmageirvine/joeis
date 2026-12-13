package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389206
 * @author Gregory Morse
 */
public class A389206 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389206() {
    super(1, new A228058(), n -> Functions.SIGMA1.z(n).subtract(Functions.CORE.z(n)));
  }
}
