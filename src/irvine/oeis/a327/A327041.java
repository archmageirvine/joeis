package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A327041 a(n) is the number whose binary indices are the union of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A327041 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327041() {
    super(s -> Z.valueOf(s.union()));
  }
}
