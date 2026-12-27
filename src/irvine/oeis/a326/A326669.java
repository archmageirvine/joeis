package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a029.A029931;

/**
 * A326669 Numbers k such that the average position of the ones in the binary expansion of k is an integer.
 * @author Gregory Morse
 */
public class A326669 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326669() {
    super(1, 0, new A029931(), (k, sum) -> k > 0 && sum.mod(Integer.bitCount(k)) == 0);
  }
}
