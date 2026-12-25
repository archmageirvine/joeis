package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327192 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the least possible value of max(x, y).
 * @author Gregory Morse
 */
public class A327192 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327192() {
    super(Mode.MAX);
  }
}
