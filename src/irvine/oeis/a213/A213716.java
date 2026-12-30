package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A213716 Complement of A213715.
 * @author Gregory Morse
 */
public class A213716 extends ComplementSequence {

  /** Construct the sequence. */
  public A213716() {
    super(1, Z.ONE, new A213715().skip(1));
  }
}
