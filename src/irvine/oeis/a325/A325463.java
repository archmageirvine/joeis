package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325463 Complement of A325462.
 * @author Gregory Morse
 */
public class A325463 extends ComplementSequence {

  /** Construct the sequence. */
  public A325463() {
    super(1, Z.ONE, new A325462());
  }
}
