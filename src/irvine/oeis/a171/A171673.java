package irvine.oeis.a171;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a096.A096234;

/**
 * A171673 Numbers n with property that both n and n^2 are self numbers (A003052).
 * @author Gregory Morse
 */
public class A171673 extends FilterSequence {

  /** Construct the sequence. */
  public A171673() {
    super(1, new A000027(), t -> A096234.generator(t.longValueExact()) < 0 && A096234.generator(t.square().longValueExact()) < 0);
  }
}
