package irvine.oeis.a338;

import irvine.oeis.LongestRepeatedBinaryBlock;
import irvine.oeis.a000.A000002;

/**
 * A338624 a(n) is the length of the longest block of consecutive terms appearing twice (possibly with overlap) among the first n terms of the Kolakoski sequence (A000002).
 * @author Gregory Morse
 */
public class A338624 extends LongestRepeatedBinaryBlock {

  /** Construct the sequence. */
  public A338624() {
    super(new A000002(), false);
  }
}
