package irvine.oeis.a127;

import irvine.oeis.InverseSequence;
import irvine.oeis.a072.A072594;

/**
 * A127812 Smallest m such that A072594(m) = n.
 * @author Gregory Morse
 */
public class A127812 extends InverseSequence {

  /** Construct the sequence. */
  public A127812() {
    super(0, 0, new A072594(), 1);
  }
}
