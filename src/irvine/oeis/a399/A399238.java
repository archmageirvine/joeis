package irvine.oeis.a399;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000081;
import irvine.oeis.transform.BinomialTransformSequence;

/**
 * A399238 a(n) = Sum_{k=0..n} binomial(n, k) * T(k), where T(n) = A000081(n) for n &gt;= 1, T(0) = 1.
 * @author Gregory Morse
 */
public class A399238 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A399238() {
    super(0, new PrependSequence(new A000081().skip(), 1), 0);
  }
}
