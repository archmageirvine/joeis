package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A326031 Weight of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A326031 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326031() {
    super(s -> Z.valueOf(s.weight()));
  }
}
