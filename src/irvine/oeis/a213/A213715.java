package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.a179.A179016;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213715 a(n) = position of A179016(n) in A005187.
 * @author Gregory Morse
 */
public class A213715 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213715() {
    super(0, new A179016(), k -> Z.valueOf(A213714.inverse(k.longValueExact())));
  }
}
