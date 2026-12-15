package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326786
 * @author Gregory Morse
 */
public class A326786 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326786() {
    super(s -> Z.valueOf(s.cutConnectivity()));
  }
}
