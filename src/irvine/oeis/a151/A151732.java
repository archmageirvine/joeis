package irvine.oeis.a151;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A151732 First differences of A151731.
 * @author Gregory Morse
 */
public class A151732 extends DifferenceSequence {

  /** Construct the sequence. */
  public A151732() {
    super(0, new PrependSequence(new A151731(), Z.ZERO));
  }
}
