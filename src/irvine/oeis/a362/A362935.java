package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362935 a(n) = (A000982(n) - A132188(n))/2.
 * @author Gregory Morse
 */
public class A362935 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362935() {
    super(1, new A362934(), Z::divide2);
  }
}
