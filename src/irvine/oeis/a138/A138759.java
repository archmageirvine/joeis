package irvine.oeis.a138;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001203;

/**
 * A138759 Indices for which A001203 (continued fraction for Pi) is prime.
 * @author Gregory Morse
 */
public class A138759 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A138759() {
    super(1, 1, new A001203(), k -> k.isProbablePrime());
  }
}
