package irvine.oeis.a336;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000027;

/**
 * A336620 Numbers that are not a product of elements of A304711.
 * @author Gregory Morse
 */
public class A336620 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A336620() {
    super(new A000027(), new A336735());
  }
}
