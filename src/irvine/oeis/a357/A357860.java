package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A357860 Number of integer factorizations of n into distinct even factors.
 * @author Gregory Morse
 */
public class A357860 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A357860() {
    super(Z::isEven, true);
  }
}
