package irvine.oeis.a276;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a274.A274647;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276438 a(n) = (A274647(n)-A274647(n-1)) / n.
 * @author Gregory Morse
 */
public class A276438 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276438() {
    super(1, new DifferenceSequence(new A274647()), (n, t) -> t.divide(n));
  }
}
