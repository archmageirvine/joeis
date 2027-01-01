package irvine.oeis.a254;

import irvine.oeis.InverseSequence;
import irvine.oeis.a160.A160325;

/**
 * A254677 Least positive integer m with A160325(m) = n.
 * @author Gregory Morse
 */
public class A254677 extends InverseSequence {

  /** Construct the sequence. */
  public A254677() {
    super(1, 1, new A160325().skip(1), 1);
  }
}
