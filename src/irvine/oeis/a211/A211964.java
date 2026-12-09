package irvine.oeis.a211;

import irvine.oeis.a220.A220478;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A211964 Right triangle from the snowflake (or E-toothpick) structure of A161330 (see Comments lines for definition).
 * definition).
 * @author Gregory Morse
 */
public class A211964 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A211964() {
    super(0, new A220478(), v -> v.divide2());
  }
}
