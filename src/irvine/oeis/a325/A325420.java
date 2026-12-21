package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325420 Complement of A325419.
 * @author Gregory Morse
 */
public class A325420 extends ComplementSequence {

  /** Construct the sequence. */
  public A325420() {
    super(1, Z.ONE, new A325419());
  }
}
