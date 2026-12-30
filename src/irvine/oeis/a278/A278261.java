package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a273.A273671;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278261 a(n) = A046523(A273671(n)).
 * @author Gregory Morse
 */
public class A278261 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278261() {
    super(1, new A273671(), new A046523()::a);
  }
}
