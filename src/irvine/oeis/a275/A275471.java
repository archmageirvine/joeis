package irvine.oeis.a275;

import irvine.oeis.recur.ScaledSquareSumSequence;

/**
 * A275471 Number of ordered ways to write n as 4^k*(1+x^2+y^2)+z^2, where k,x,y,z are nonnegative integers with x &lt;= y and x == y (mod 2).
 * @author Gregory Morse
 */
public class A275471 extends ScaledSquareSumSequence {

  /** Construct the sequence. */
  public A275471() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final long x, final long y, final long z) {
    return (x & 1) == (y & 1);
  }
}
