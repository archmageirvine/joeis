package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A348192 a(0) = 0; for n &gt;= 1, a(n) = 1 + a(n - GCD(n, digital sum(n))).
 * @author Gregory Morse
 */
public class A348192 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A348192() {
    super(0, (self, n) -> self.a(n - Functions.GCD.l(n, Functions.DIGIT_SUM.l(n))).add(1), "0");
  }
}
