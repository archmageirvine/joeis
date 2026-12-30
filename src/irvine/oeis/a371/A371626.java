package irvine.oeis.a371;

import irvine.math.cr.CR;
import irvine.oeis.a367.A367193;

/**
 * A371626 The y-coordinate of the point where x + y = n, x is an integer and x/y is as close as possible to phi (by absolute difference).
 * @author Gregory Morse
 */
public class A371626 extends A367193 {

  /** Construct the sequence. */
  public A371626() {
    super(CR.PHI, true);
  }
}
