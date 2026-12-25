package irvine.oeis.a327;

import irvine.oeis.base.BinarySplitExtremum;

/**
 * A327190 For any n &gt; 0: consider the different ways to split the binary representation of 2*n+1 into two nonempty parts, say with value x and y; a(n) is the least possible value of x * y.
 * @author Gregory Morse
 */
public class A327190 extends BinarySplitExtremum {

  /** Construct the sequence. */
  public A327190() {
    super(Mode.PRODUCT);
  }
}
