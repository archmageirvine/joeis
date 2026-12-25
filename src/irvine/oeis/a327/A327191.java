package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327191 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the least possible value of abs(x - y).
 * @author Gregory Morse
 */
public class A327191 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327191() {
    super(Mode.DIFFERENCE);
  }
}
