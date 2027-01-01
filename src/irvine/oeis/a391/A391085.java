package irvine.oeis.a391;

import irvine.oeis.FilterSequence;
import irvine.oeis.a129.A129575;
import irvine.oeis.a322.A322857;

/**
 * A391085 Exponential abundant numbers that are not exponential unitary abundant.
 * @author Gregory Morse
 */
public class A391085 extends FilterSequence {

  private static final A322857 SIGMA = new A322857();

  /** Construct the sequence. */
  public A391085() {
    super(1, new A129575(), n -> SIGMA.a(n).compareTo(n.multiply2()) <= 0);
  }
}
