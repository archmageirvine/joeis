package irvine.oeis.a378;

import irvine.oeis.a014.A014675;
import irvine.oeis.base.InverseRunLengthArray;

/**
 * A378398 Rectangular array read by descending antidiagonals: (row 1) = u, and for n &gt;= 2, (row  n) = u-inverse runlength sequence of u, where u = A014675 (an infinite Fibonacci word). See Comments.
 * @author Gregory Morse
 */
public class A378398 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A378398() {
    super(new A014675());
  }
}
