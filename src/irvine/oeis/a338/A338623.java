package irvine.oeis.a338;

import irvine.oeis.LongestRepeatedBinaryBlock;
import irvine.oeis.a010.A010060;

/**
 * A338623 a(n) is the length of the longest block of consecutive terms appearing twice (possibly with overlap) among the first n terms of the Thue-Morse sequence (A010060).
 * @author Gregory Morse
 */
public class A338623 extends LongestRepeatedBinaryBlock {

  /** Construct the sequence. */
  public A338623() {
    super(new A010060(), false);
  }
}
