package irvine.oeis.a330;

import irvine.oeis.base.BinaryShuffleExtremum;

/**
 * A330956 For any n &gt;= 0: consider all pairs of numbers (x, y) whose binary representations can be interleaved (or shuffled) to produce the binary representation of n (possibly with leading zeros); a(n) is the greatest possible value of min(x, y).
 * @author Gregory Morse
 */
public class A330956 extends BinaryShuffleExtremum {

  /** Construct the sequence. */
  public A330956() {
    super(Mode.MIN);
  }
}
