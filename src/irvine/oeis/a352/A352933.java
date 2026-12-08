package irvine.oeis.a352;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a121.A121216;

/**
 * A352933 First differences of A121216.
 * @author Gregory Morse
 */
public class A352933 extends DifferenceSequence {

  /** Construct the sequence. */
  public A352933() {
    super(1, new A121216());
  }
}
