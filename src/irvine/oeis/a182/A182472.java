package irvine.oeis.a182;

import irvine.oeis.InverseSequence;

/**
 * A182472 Smallest m such that A182458(m) = n.
 * @author Gregory Morse
 */
public class A182472 extends InverseSequence {

  /** Construct the sequence. */
  public A182472() {
    super(0, 0, new A182458(), 0);
  }
}
