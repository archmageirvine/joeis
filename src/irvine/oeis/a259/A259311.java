package irvine.oeis.a259;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a098.A098058;

/**
 * A259311 First differences of A098058.
 * @author Gregory Morse
 */
public class A259311 extends DifferenceSequence {

  /** Construct the sequence. */
  public A259311() {
    super(1, new A098058());
  }
}
