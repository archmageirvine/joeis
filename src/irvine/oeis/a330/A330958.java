package irvine.oeis.a330;

import irvine.oeis.base.BinaryShuffleExtremum;

/**
 * A330958 For any n &gt;= 0: consider all pairs of numbers (x, y) whose binary representations can be interleaved (or shuffled) to produce the binary representation of n (possibly with leading zeros); a(n) is the least possible value of x OR y (where OR denotes the bitwise OR operator).
 * @author Gregory Morse
 */
public class A330958 extends BinaryShuffleExtremum {

  /** Construct the sequence. */
  public A330958() {
    super(Mode.OR);
  }
}
