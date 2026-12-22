package irvine.oeis.a282;

import irvine.oeis.BijectiveNumeration;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282239 a(n) = Fibonacci(n) represented in bijective base-8 numeration.
 * @author Gregory Morse
 */
public class A282239 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282239() {
    super(1, new A000045().skip(), v -> BijectiveNumeration.encode(v, 8));
  }
}
