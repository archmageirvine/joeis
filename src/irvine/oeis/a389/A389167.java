package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389167
 * @author Gregory Morse
 */
public class A389167 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389167() {
    super(1, new A228058(), Functions.RAD::z);
  }
}
