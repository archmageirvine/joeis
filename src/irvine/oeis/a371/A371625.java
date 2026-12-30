package irvine.oeis.a371;

import irvine.math.cr.CR;
import irvine.oeis.a367.A367193;

/**
 * A371625 The x-coordinate of the point (x,y) where x + y = n, x is an integer, and x/y is as close as possible to phi (by absolute difference).
 * @author Gregory Morse
 */
public class A371625 extends A367193 {

  /** Construct the sequence. */
  public A371625() {
    super(CR.PHI, false);
  }
}
