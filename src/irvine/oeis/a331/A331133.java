package irvine.oeis.a331;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331133 a(n) = Sum_{i=1..n} d(i)^2*d(i+1)/2, where d(n) = A000005(n).
 * @author Gregory Morse
 */
public class A331133 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331133() {
    super(1, new A331132(), n -> n.divide2());
  }
}
