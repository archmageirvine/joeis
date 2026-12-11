package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A213728 Binary complement of A213729.
 * @author Gregory Morse
 */
public class A213728 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A213728() {
    super(0, (n, s) -> Z.valueOf(1).subtract(s[0].a(n)),
      source(0, new A213729()));
  }
}
