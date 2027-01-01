package irvine.oeis.a359;

import irvine.oeis.a355.A355868;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359671 a(n) = coefficient of x^n in A(x) where 1 = Sum_{n=-oo..+oo} (x^n - x*A(x))^n.
 * @author Gregory Morse
 */
public class A359671 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359671() {
    super(0, new A355868(), n -> n.multiply2());
  }
}
