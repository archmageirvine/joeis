package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373793 First differences of A373792, halved.
 * @author Gregory Morse
 */
public class A373793 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A373793() {
    super(38, new DifferenceSequence(38, new A373792().skip(37)), Z::divide2);
  }
}
