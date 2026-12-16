package irvine.oeis.a327;

import irvine.oeis.InverseSequence;

/**
 * A327147 Smallest BII-number of a set-system with spanning edge-connectivity n.
 * @author Gregory Morse
 */
public class A327147 extends InverseSequence {

  /** Construct the sequence. */
  public A327147() {
    super(0, 0, new A327144());
  }
}
