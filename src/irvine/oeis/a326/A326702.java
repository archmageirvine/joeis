package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326702 Number of distinct vertices in the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A326702 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326702() {
    super(s -> Z.valueOf(s.vertices()));
  }
}
