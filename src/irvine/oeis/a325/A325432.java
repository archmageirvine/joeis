package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325432 Complement of A325431.
 * @author Gregory Morse
 */
public class A325432 extends ComplementSequence {

  /** Construct the sequence. */
  public A325432() {
    super(1, Z.ONE, new A325431());
  }
}
