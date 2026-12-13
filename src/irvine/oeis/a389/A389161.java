package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a350.A350389;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389161
 * @author Gregory Morse
 */
public class A389161 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389161() {
    super(1, new A228058(), new A350389()::a);
  }
}
