package irvine.oeis.a371;

import irvine.math.cr.CR;
import irvine.oeis.a367.A367193;

/**
 * A371627 The x-coordinate of the point where x + y = n, x is an integer and x/y is as close as possible to 1/phi.
 * @author Gregory Morse
 */
public class A371627 extends A367193 {

  /** Construct the sequence. */
  public A371627() {
    super(CR.PHI.inverse(), false);
  }
}
