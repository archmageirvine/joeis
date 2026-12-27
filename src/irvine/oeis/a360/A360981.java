package irvine.oeis.a360;

import irvine.oeis.a180.A180938;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360981 a(n) is the least positive multiple of n that is an evil number (A001969).
 * @author Gregory Morse
 */
public class A360981 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A360981() {
    super(1, new A180938(), (n, k) -> k.multiply(n));
  }
}
