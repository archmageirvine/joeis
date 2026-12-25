package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327187 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the least possible value of x XOR y (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A327187 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327187() {
    super(Mode.XOR);
  }
}
