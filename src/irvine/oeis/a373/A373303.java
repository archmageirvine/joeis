package irvine.oeis.a373;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a371.A371176;

/**
 * A373303 First differences of A371176.
 * @author Gregory Morse
 */
public class A373303 extends DifferenceSequence {

  /** Construct the sequence. */
  public A373303() {
    super(1, new A371176());
  }
}
