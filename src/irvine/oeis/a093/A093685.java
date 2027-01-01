package irvine.oeis.a093;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000142;

/**
 * A093685 In binary representation: numbers not occurring in their factorial.
 * @author Gregory Morse
 */
public class A093685 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A093685() {
    super(1, 0, new A000142(), (k, n) -> !n.toString(2).contains(Integer.toBinaryString(k)));
  }
}
