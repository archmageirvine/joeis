package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A207967 Numbers that match non-irreducible polynomials over {0,1,2}; complement of A207966.
 * @author Gregory Morse
 */
public class A207967 extends ComplementSequence {

  /** Construct the sequence. */
  public A207967() {
    super(1, Z.ONE, new A207966());
  }
}
