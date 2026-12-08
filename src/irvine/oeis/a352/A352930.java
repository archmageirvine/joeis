package irvine.oeis.a352;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a093.A093714;

/**
 * A352930 First differences of A093714.
 * @author Gregory Morse
 */
public class A352930 extends DifferenceSequence {

  /** Construct the sequence. */
  public A352930() {
    super(1, new A093714());
  }
}
