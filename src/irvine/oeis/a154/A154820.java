package irvine.oeis.a154;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a165.A165330;

/**
 * A154820 Numbers whose trajectory under iteration of sum of cubes of digits eventually turns out to follow the cyclic iteration of 133, 55, 250.
 * @author Gregory Morse
 */
public class A154820 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A154820() {
    super(1, 0, new A165330(), v -> v.longValue() == 133 || v.longValue() == 55 || v.longValue() == 250);
  }
}
