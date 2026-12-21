package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325430 Complement of A325429.
 * @author Gregory Morse
 */
public class A325430 extends ComplementSequence {

  /** Construct the sequence. */
  public A325430() {
    super(1, Z.ONE, new A325429());
  }
}
