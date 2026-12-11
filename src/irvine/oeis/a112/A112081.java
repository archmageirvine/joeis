package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112081 A112080(n)/2.
 * @author Gregory Morse
 */
public class A112081 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112081() {
    super(1, new A112080(), Z::divide2);
  }
}
