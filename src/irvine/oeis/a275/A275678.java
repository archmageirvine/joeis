package irvine.oeis.a275;

import irvine.oeis.recur.ScaledSquareSumSequence;

/**
 * A275678 Number of ordered ways to write n as 4^k*(1+4*x^2+y^2) + z^2, where k,x,y,z are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A275678 extends ScaledSquareSumSequence {

  /** Construct the sequence. */
  public A275678() {
    super(4, 1);
  }
}
