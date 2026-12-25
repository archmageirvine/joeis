package irvine.oeis.a378;

import irvine.oeis.a003.A003842;
import irvine.oeis.base.InverseRunLengthArray;

/**
 * A378397 Rectangular array read by descending antidiagonals: (row 1) = u, and for n &gt;= 2, (row  n) = u-inverse runlength sequence of u, where u = A003842 (an infinite Fibonacci word). See Comments.
 * @author Gregory Morse
 */
public class A378397 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A378397() {
    super(new A003842());
  }
}
