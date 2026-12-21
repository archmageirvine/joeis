package irvine.oeis.a319;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a316.A316441;

/**
 * A319239 Positions of nonzero terms in A316441, the list of coefficients in the expansion of Product_{n &gt; 1} 1/(1 + 1/n^s).
 * @author Gregory Morse
 */
public class A319239 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A319239() {
    super(1, 1, new A316441(), FilterSequence.NONZERO);
  }
}
