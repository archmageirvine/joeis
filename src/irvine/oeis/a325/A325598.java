package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325598 Complement of A325597.
 * @author Gregory Morse
 */
public class A325598 extends ComplementSequence {

  /** Construct the sequence. */
  public A325598() {
    super(1, Z.ONE, new A325597());
  }
}
