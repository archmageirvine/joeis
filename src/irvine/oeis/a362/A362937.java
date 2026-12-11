package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362937 a(n) = (A000982(n) - A362931(n))/2.
 * @author Gregory Morse
 */
public class A362937 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362937() {
    super(1, new A362936(), Z::divide2);
  }
}
