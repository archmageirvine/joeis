package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a392.A392877;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A376417 a(n) = n - A276076(A276075(n)), where A276075 and A276076 are factorial base log and exp-functions.
 * @author Gregory Morse
 */
public class A376417 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A376417() {
    super(1, (n, s) -> Z.valueOf(n).subtract(s[0].a(n)),
      source(1, new A392877()));
  }
}
