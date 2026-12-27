package irvine.oeis.a225;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a121.A121347;

/**
 * A225515 First differences of A121347.
 * @author Gregory Morse
 */
public class A225515 extends DifferenceSequence {

  /** Construct the sequence. */
  public A225515() {
    super(1, new A121347());
  }
}
