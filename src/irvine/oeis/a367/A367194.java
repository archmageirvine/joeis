package irvine.oeis.a367;

import irvine.math.cr.CR;

/**
 * A367194 The y-coordinate of the point where x + y = n, x and y are integers and x/y is as close as possible to Pi.
 * @author Gregory Morse
 */
public class A367194 extends A367193 {

  /** Construct the sequence. */
  public A367194() {
    super(CR.PI, true);
  }
}
