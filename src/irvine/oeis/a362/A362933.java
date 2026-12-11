package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362933 a(n) = (A132188(n) - A362931(n))/2.
 * @author Gregory Morse
 */
public class A362933 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362933() {
    super(1, new A362932(), Z::divide2);
  }
}
