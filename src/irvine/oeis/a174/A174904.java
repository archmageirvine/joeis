package irvine.oeis.a174;

import irvine.oeis.InverseSequence;

/**
 * A174904 Smallest number m such that A174903(m) = n.
 * @author Gregory Morse
 */
public class A174904 extends InverseSequence {

  /** Construct the sequence. */
  public A174904() {
    super(0, 0, new A174903(), 1);
  }
}
