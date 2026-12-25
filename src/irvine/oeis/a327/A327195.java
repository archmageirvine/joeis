package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327195 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the least possible value of abs(x^2 - y^2).
 * @author Gregory Morse
 */
public class A327195 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327195() {
    super(Mode.SQUARE_DIFFERENCE);
  }
}
