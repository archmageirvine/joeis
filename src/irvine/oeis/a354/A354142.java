package irvine.oeis.a354;

import irvine.oeis.a352.A352808;
import irvine.oeis.transform.LeastMissingValueSequence;

/**
 * A354142 a(n) = smallest number missing from A352808 after A352808(n) has been found.
 * @author Gregory Morse
 */
public class A354142 extends LeastMissingValueSequence {

  /** Construct the sequence. */
  public A354142() {
    super(0, new A352808());
  }
}
