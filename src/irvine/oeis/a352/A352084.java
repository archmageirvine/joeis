package irvine.oeis.a352;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352084 Integers m such that wt(m) divides wt(m^2) where wt(m) = A000120(m) is the binary weight of m.
 * @author Gregory Morse
 */
public class A352084 extends FilterSequence {

  /** Construct the sequence. */
  public A352084() {
    super(1, new A000027(), k -> k.square().bitCount() % k.bitCount() == 0);
  }
}
