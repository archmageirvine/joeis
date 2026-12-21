package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325418 Complement of A325417.
 * @author Gregory Morse
 */
public class A325418 extends ComplementSequence {

  /** Construct the sequence. */
  public A325418() {
    super(1, Z.ONE, new A325417());
  }
}
