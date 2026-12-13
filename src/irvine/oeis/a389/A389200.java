package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a351.A351568;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389200
 * @author Gregory Morse
 */
public class A389200 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389200() {
    super(1, new A228058(), new A351568()::a);
  }
}
