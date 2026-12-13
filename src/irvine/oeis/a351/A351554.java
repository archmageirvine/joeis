package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351554
 * @author Gregory Morse
 */
public class A351554 extends FilterSequence {

  /** Construct the sequence. */
  public A351554() {
    super(1, new A000027(), n -> A351555.violations(n) == 0);
  }
}
