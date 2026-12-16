package irvine.oeis.a327;

import irvine.oeis.InverseSequence;
import irvine.oeis.a326.A326786;

/**
 * A327234 Smallest BII-number of a set-system with cut-connectivity n.
 * @author Gregory Morse
 */
public class A327234 extends InverseSequence {

  /** Construct the sequence. */
  public A327234() {
    super(0, 0, new A326786());
  }
}
