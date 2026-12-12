package irvine.oeis.a179;

import irvine.oeis.a007.A007088;
import irvine.oeis.a080.A080069;
import irvine.oeis.base.DigitSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179758 Binary expansions of A080069 (A080070) concatenated together to a single binary sequence, so that from each term of A080069, the most significant bits come before the least significant bits.
 * @author Gregory Morse
 */
public class A179758 extends DigitSequence {

  /** Construct the sequence. */
  public A179758() {
    super(new SimpleTransformSequence(1, new A080069().skip(), new A007088()::a));
  }
}
