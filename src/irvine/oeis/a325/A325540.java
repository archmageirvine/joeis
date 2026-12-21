package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325540 Complement of A325539.
 * @author Gregory Morse
 */
public class A325540 extends ComplementSequence {

  /** Construct the sequence. */
  public A325540() {
    super(1, Z.ONE, new A325539());
  }
}
