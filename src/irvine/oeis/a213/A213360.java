package irvine.oeis.a213;

import irvine.oeis.a161.A161330;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213360 Snowflake sequence starting with six E-toothpicks.
 * @author Gregory Morse
 */
public class A213360 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213360() {
    super(0, new A161330().skip(1), v -> v.subtract(2));
  }
}
