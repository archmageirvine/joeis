package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A327104 Maximum vertex-degree of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A327104 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327104() {
    super(s -> Z.valueOf(s.maxDegree()));
  }
}
