package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325443 Complement of A325442.
 * @author Gregory Morse
 */
public class A325443 extends ComplementSequence {

  /** Construct the sequence. */
  public A325443() {
    super(1, Z.ONE, new A325442());
  }
}
