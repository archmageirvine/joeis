package irvine.oeis.a137;

import irvine.oeis.InverseSequence;

/**
 * A137673 Smallest m such that A137671(m) = n.
 * @author Gregory Morse
 */
public class A137673 extends InverseSequence {

  /** Construct the sequence. */
  public A137673() {
    super(1, new A137671());
  }
}
