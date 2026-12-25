package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327193 For any n &gt;= 0: consider the different ways to split the binary representation of n into two (possibly empty) parts, say with value x and y; a(n) is the greatest possible value of min(x, y).
 * @author Gregory Morse
 */
public class A327193 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327193() {
    super(Mode.MIN);
  }
}
