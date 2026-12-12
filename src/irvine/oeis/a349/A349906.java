package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A349906 Number of factorizations of n into even factors &gt; 1 (a(1) = 1 by convention).
 * @author Gregory Morse
 */
public class A349906 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A349906() {
    super(Z::isEven, false);
  }
}
