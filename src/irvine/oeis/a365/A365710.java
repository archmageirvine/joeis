package irvine.oeis.a365;

import irvine.factor.factor.Jaguar;
import irvine.oeis.a126.A126706;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365710 a(n) = second smallest distinct prime factor of A126706(n).
 * @author Gregory Morse
 */
public class A365710 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365710() {
    super(1, new A126706(), k -> Jaguar.factor(k).toZArray()[1]);
  }
}
