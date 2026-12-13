package irvine.oeis.a389;

import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389164
 * @author Gregory Morse
 */
public class A389164 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389164() {
    super(1, new A228058(), new A048250()::a);
  }
}
