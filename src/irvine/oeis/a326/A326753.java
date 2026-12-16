package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326753 Number of connected components of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A326753 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326753() {
    super(s -> Z.valueOf(s.components()));
  }
}
