package irvine.oeis.a118;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000587;

/**
 * A118018 Indices of prime complementary Bell numbers (in absolute value).
 * @author Georg Fischer
 */
public class A118018 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A118018() {
    super(1, 0, new A000587(), t -> t.abs().bigIntegerValue().isProbablePrime(80));
  }
}
