package irvine.oeis.a119;

import irvine.oeis.FilterSequence;
import irvine.oeis.a076.A076368;

/**
 * A119912 Scan A076368, discard any nonprimes.
 * @author Gregory Morse
 */
public class A119912 extends FilterSequence {

  /** Construct the sequence. */
  public A119912() {
    super(0, new A076368(), PRIME);
  }
}
