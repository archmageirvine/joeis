package irvine.oeis.a275;

import irvine.oeis.recur.ScaledSquareSumSequence;

/**
 * A275675 Number of ordered ways to write n as 4^k*(1+x^2+y^2)+5*z^2, where k,x,y,z are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A275675 extends ScaledSquareSumSequence {

  /** Construct the sequence. */
  public A275675() {
    super(1, 5);
  }
}
