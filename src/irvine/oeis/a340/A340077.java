package irvine.oeis.a340;

import irvine.oeis.FilterSequence;
import irvine.oeis.a339.A339879;

/**
 * A340077 Odd numbers k for which k-1 is a multiple of A053575(k) [the odd part of phi(k)].
 * @author Gregory Morse
 */
public class A340077 extends FilterSequence {

  /** Construct the sequence. */
  public A340077() {
    super(1, new A339879(), n -> n.isOdd());
  }
}
