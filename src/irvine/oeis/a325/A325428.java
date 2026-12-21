package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325428 Complement of A325427.
 * @author Gregory Morse
 */
public class A325428 extends ComplementSequence {

  /** Construct the sequence. */
  public A325428() {
    super(1, Z.ONE, new A325427());
  }
}
