package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A325441 Complement of A325440.
 * @author Gregory Morse
 */
public class A325441 extends ComplementSequence {

  /** Construct the sequence. */
  public A325441() {
    super(1, Z.ONE, new A325440());
  }
}
