package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327188 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the greatest possible value of x AND y (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A327188 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327188() {
    super(Mode.AND);
  }
}
