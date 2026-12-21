package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325426 Complement of A325425.
 * @author Gregory Morse
 */
public class A325426 extends ComplementSequence {

  /** Construct the sequence. */
  public A325426() {
    super(1, Z.ONE, new A325425());
  }
}
