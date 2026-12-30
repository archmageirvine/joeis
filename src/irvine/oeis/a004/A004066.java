package irvine.oeis.a004;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000512;
import irvine.oeis.a000.A000840;

/**
 * A004066 Number of simple regular trivalent bicolored graphs with 2n nodes.
 * @author Gregory Morse
 */
public class A004066 extends Combiner {

  /** Construct the sequence. */
  public A004066() {
    super(1, new A000512(), new A000840(), AVERAGE);
  }
}
