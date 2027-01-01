package irvine.oeis.a186;

import irvine.math.cr.CR;

/**
 * A186207 The first n-digit prime in the decimal expansion of 1/Pi.
 * @author Gregory Morse
 */
public class A186207 extends A186205 {

  /** Construct the sequence. */
  public A186207() {
    super(CR.PI.inverse());
  }
}
