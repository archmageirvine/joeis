package irvine.oeis.a282;

import irvine.oeis.BijectiveNumeration;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282234 a(n) = Fibonacci(n) represented in bijective base-3 numeration.
 * @author Gregory Morse
 */
public class A282234 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282234() {
    super(1, new A000045().skip(), v -> BijectiveNumeration.encode(v, 3));
  }
}
