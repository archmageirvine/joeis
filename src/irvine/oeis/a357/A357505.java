package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A357505 Numbers that are not sum of two distinct triangular numbers.
 * @author Gregory Morse
 */
public class A357505 extends ComplementSequence {

  /** Construct the sequence. */
  public A357505() {
    super(1, Z.ZERO, new A357504());
  }
}
