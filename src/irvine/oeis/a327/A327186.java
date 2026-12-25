package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327186 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the least possible value of x OR y (where OR denotes the bitwise OR operator).
 * @author Gregory Morse
 */
public class A327186 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327186() {
    super(Mode.OR);
  }
}
