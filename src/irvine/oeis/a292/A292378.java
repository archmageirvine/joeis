package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A292378 a(n) = 1 + A292377(n) - A292375(n).
 * @author Gregory Morse
 */
public class A292378 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A292378() {
    super(1, (n, s) -> Z.valueOf(1).add(s[1].a(n).subtract(s[0].a(n))),
      source(1, new A292375()), source(1, new A292377()));
  }
}
