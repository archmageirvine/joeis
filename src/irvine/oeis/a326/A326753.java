package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326753
 * @author Gregory Morse
 */
public class A326753 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326753() {
    super(s -> Z.valueOf(s.components()));
  }
}
