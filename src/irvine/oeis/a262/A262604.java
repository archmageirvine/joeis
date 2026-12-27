package irvine.oeis.a262;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a252.A252022;

/**
 * A262604 First difference of A252022.
 * @author Gregory Morse
 */
public class A262604 extends DifferenceSequence {

  /** Construct the sequence. */
  public A262604() {
    super(1, new A252022());
  }
}
