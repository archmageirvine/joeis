package irvine.oeis.a330;

import irvine.oeis.base.BinaryShuffleExtremum;

/**
 * A330959 For any n &gt;= 0: consider all pairs of numbers (x, y) whose binary representations can be interleaved (or shuffled) to produce the binary representation of n (possibly with leading zeros); a(n) is the least possible value of x XOR y (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A330959 extends BinaryShuffleExtremum {

  /** Construct the sequence. */
  public A330959() {
    super(Mode.XOR);
  }
}
