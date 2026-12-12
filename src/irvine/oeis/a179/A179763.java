package irvine.oeis.a179;

import irvine.oeis.a007.A007088;
import irvine.oeis.base.DigitSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179763 Binary expansions of A179757 concatenated together to a single binary sequence, so that from each term of A179757, the most significant bits come before the least significant bits.
 * @author Gregory Morse
 */
public class A179763 extends DigitSequence {

  /** Construct the sequence. */
  public A179763() {
    super(new SimpleTransformSequence(new A179757(), new A007088()::a));
  }
}
