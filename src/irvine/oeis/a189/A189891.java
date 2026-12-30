package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a085.A085104;

/**
 * A189891 Complement of A085104.
 * @author Gregory Morse
 */
public class A189891 extends ComplementSequence {

  /** Construct the sequence. */
  public A189891() {
    super(1, Z.ONE, new A085104());
  }
}
