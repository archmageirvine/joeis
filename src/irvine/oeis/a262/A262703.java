package irvine.oeis.a262;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a252.A252001;

/**
 * A262703 First differences of A252001.
 * @author Gregory Morse
 */
public class A262703 extends DifferenceSequence {

  /** Construct the sequence. */
  public A262703() {
    super(1, new A252001());
  }
}
