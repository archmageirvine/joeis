package irvine.oeis.a399;

import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A399378 Numbers k that are multiples of A399376(k), where A399376(k) = {Smallest prime not dividing k'}^{the least significant nonzero digit in primorial base representation of k'}, and k' stands for A003415(k), the arithmetic derivative of k.
 * @author Gregory Morse
 */
public class A399378 extends FilterSequence {

  private static final DirectSequence DIVISOR = new A399376();

  /** Construct the sequence. */
  public A399378() {
    super(1, new A001477(), n -> n.mod(DIVISOR.a(n)).isZero());
  }
}
