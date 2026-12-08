package irvine.oeis.a172;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A172311 First differences of A172310.
 * @author Gregory Morse
 */
public class A172311 extends DifferenceSequence {

  /** Construct the sequence. */
  public A172311() {
    super(0, new PrependSequence(new A172310(), 0));
  }
}
