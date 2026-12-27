package irvine.oeis.a374;

import irvine.oeis.FilterSequence;
import irvine.oeis.a339.A339216;

/**
 * A374103 Numbers k such that k and k+2 are both prime binary self (or Colombian) numbers (A374102).
 * @author Gregory Morse
 */
public class A374103 extends FilterSequence {

  /** Construct the sequence. */
  public A374103() {
    super(1, new A339216(), t -> t.isProbablePrime() && t.add(2).isProbablePrime());
  }
}
