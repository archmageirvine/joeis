package irvine.oeis.a254;

import irvine.oeis.InverseSequence;

/**
 * A254680 Least positive integer m with A254661(m) = n.
 * @author Gregory Morse
 */
public class A254680 extends InverseSequence {

  /** Construct the sequence. */
  public A254680() {
    super(1, 1, new A254661().skip(1), 1);
  }
}
