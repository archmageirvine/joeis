package irvine.oeis.a275;

import irvine.oeis.recur.ScaledSquareSumSequence;

/**
 * A275656 Number of ordered ways to write n as 4^k*(1+x^2+y^2)+z^2, where k,x,y,z are nonnegative integers with x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A275656 extends ScaledSquareSumSequence {

  /** Construct the sequence. */
  public A275656() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final long x, final long y, final long z) {
    return y <= z;
  }
}
