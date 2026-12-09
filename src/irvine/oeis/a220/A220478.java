package irvine.oeis.a220;

import irvine.oeis.a161.A161336;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220478 Equilateral triangle from the snowflake (or E-toothpick) structure of A161330 (see Comments lines for definition).
 * definition).
 * @author Gregory Morse
 */
public class A220478 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220478() {
    super(0, new A161336(), (n, v) -> v.add(n));
  }
}
