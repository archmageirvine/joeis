package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a259.A259934;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278232 a(n) = Least number with the prime signature of A259934(n).
 * @author Gregory Morse
 */
public class A278232 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278232() {
    super(1, new A259934().skip(1), new A046523()::a);
  }
}
