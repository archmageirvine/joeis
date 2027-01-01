package irvine.oeis.a171;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A171781 Numbers for which the second bit of the binary expansion is equal to the last bit.
 * @author Gregory Morse
 */
public class A171781 extends FilterSequence {

  /** Construct the sequence. */
  public A171781() {
    super(1, new A000027(), n -> n.bitLength() > 1 && n.testBit(n.bitLength() - 2) == n.isOdd());
  }
}
