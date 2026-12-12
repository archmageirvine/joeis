package irvine.oeis.a260;

import irvine.oeis.a005.A005732;
import irvine.oeis.a006.A006600;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A260417 Number of triple-crossings of diagonals in the regular 2n-gon.
 * @author Gregory Morse
 */
public class A260417 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A260417() {
    super(2, (n, s) -> s[0].a(2 * n).subtract(s[1].a(2 * n)),
      source(3, new A005732()), source(3, new A006600()));
  }
}
