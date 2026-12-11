package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a091.A091732;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A323413 Infinitary analog of cototient function A051953: a(n) = n - A091732(n).
 * @author Gregory Morse
 */
public class A323413 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A323413() {
    super(1, (n, s) -> Z.valueOf(n).subtract(s[0].a(n)),
      source(1, new A091732()));
  }
}
