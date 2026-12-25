package irvine.oeis.a366;

import irvine.oeis.PrependSequence;
import irvine.oeis.QuotientSequence;
import irvine.oeis.a144.A144845;

/**
 * A366572 a(n) = denominator(Bernoulli(n, x)) / denominator(Bernoulli''(n, x)).
 * @author Gregory Morse
 */
public class A366572 extends QuotientSequence {

  /** Construct the sequence. */
  public A366572() {
    super(0, new A144845(), new PrependSequence(0, new A366168(), 1));
  }
}
