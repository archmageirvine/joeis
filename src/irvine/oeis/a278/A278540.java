package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a235.A235201;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278540 a(n) = A046523(A235201(n)).
 * @author Gregory Morse
 */
public class A278540 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278540() {
    super(1, new A235201().skip(), new A046523()::a);
  }
}
