package irvine.oeis.a330;

import irvine.oeis.base.BinaryShuffleExtremum;

/**
 * A330960 For any n &gt;= 0: consider all pairs of numbers (x, y) whose binary representations can be interleaved (or shuffled) to produce the binary representation of n (possibly with leading zeros); a(n) is the least possible value of x + y.
 * @author Gregory Morse
 */
public class A330960 extends BinaryShuffleExtremum {

  /** Construct the sequence. */
  public A330960() {
    super(Mode.SUM);
  }
}
