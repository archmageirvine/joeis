package irvine.oeis.a330;

import irvine.oeis.base.BinaryShuffleExtremum;

/**
 * A330961 For any n &gt;= 0: consider all pairs of numbers (x, y) whose binary representations can be interleaved (or shuffled) to produce the binary representation of n (possibly with leading zeros); a(n) is the least possible value of abs(x - y).
 * @author Gregory Morse
 */
public class A330961 extends BinaryShuffleExtremum {

  /** Construct the sequence. */
  public A330961() {
    super(Mode.DIFFERENCE);
  }
}
