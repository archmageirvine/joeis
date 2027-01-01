package irvine.oeis.a254;

import irvine.oeis.InverseSequence;

/**
 * A254639 Least positive integer m such that A254631(m) = n.
 * @author Gregory Morse
 */
public class A254639 extends InverseSequence {

  /** Construct the sequence. */
  public A254639() {
    super(1, 1, new A254631().skip(1), 1);
  }
}
