package irvine.oeis.a305;

import irvine.oeis.a175.A175851;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A305806 M\u00f6bius transform of A175851.
 * @author Gregory Morse
 */
public class A305806 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A305806() {
    super(0, new A175851(), 0);
    super.next();
    setOffset(1);
  }
}
