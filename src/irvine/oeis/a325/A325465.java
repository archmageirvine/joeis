package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325465 Complement of A325464.
 * @author Gregory Morse
 */
public class A325465 extends ComplementSequence {

  /** Construct the sequence. */
  public A325465() {
    super(1, Z.ONE, new A325464());
  }
}
