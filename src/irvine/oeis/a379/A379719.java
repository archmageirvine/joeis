package irvine.oeis.a379;

import irvine.oeis.AbsoluteGreedySequence;

/**
 * A379719 a(0) = 0, and for any n &gt; 0, a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference of a(n-1) and a(n) is a power of 2; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A379719 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A379719() {
    super(0, (u, v) -> u.subtract(v).abs().bitCount() == 1, 0);
  }
}
