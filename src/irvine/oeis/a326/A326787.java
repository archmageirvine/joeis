package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326787
 * @author Gregory Morse
 */
public class A326787 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326787() {
    super(s -> Z.valueOf(s.edgeConnectivity()));
  }
}
