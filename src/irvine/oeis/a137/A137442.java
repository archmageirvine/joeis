package irvine.oeis.a137;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000037;
import irvine.oeis.a000.A000290;

/**
 * A137442 n^2 followed by smallest integer not yet listed.
 * @author Gregory Morse
 */
public class A137442 extends InterleaveSequence {

  /** Construct the sequence. */
  public A137442() {
    super(1, new A000290().skip(1), new A000037());
  }
}
