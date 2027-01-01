package irvine.oeis.a275;

import irvine.oeis.a199.A199134;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275893 a(n) = A199134(n+1)-1.
 * @author Gregory Morse
 */
public class A275893 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275893() {
    super(0, new A199134(), v -> v.subtract(1));
  }
}
