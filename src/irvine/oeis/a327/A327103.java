package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A327103 Minimum vertex-degree in the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A327103 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327103() {
    super(s -> Z.valueOf(s.minDegree()));
  }
}
