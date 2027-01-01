package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A163142 Integers n such that exactly 80 percent of the digits in base 2 are 1's.
 * @author Gregory Morse
 */
public class A163142 extends FilterSequence {

  /** Construct the sequence. */
  public A163142() {
    super(1, new A000027(), n -> 5L * n.bitCount() == 4L * n.bitLength());
  }
}
