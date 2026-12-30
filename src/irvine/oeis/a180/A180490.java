package irvine.oeis.a180;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A180490 Numbers k such that (A000120(k))^2 divides k.
 * @author Gregory Morse
 */
public class A180490 extends FilterSequence {

  /** Construct the sequence. */
  public A180490() {
    super(1, new A000027(), k -> k.mod((long) k.bitCount() * k.bitCount()) == 0);
  }
}
