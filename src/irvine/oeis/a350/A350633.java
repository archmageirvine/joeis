package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A350633 First differences of A350632.
 * @author Gregory Morse
 */
public class A350633 extends DifferenceSequence {

  /** Construct the sequence. */
  public A350633() {
    super(0, new PrependSequence(new A350632(), Z.ZERO));
  }
}
