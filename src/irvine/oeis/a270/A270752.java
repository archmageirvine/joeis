package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270752 (r,1)-greedy sequence, where r(k) = 1/(k*e).
 * @author Gregory Morse
 */
public class A270752 extends A270746 {

  /** Construct the sequence. */
  public A270752() {
    super(n -> CR.E.multiply(n).inverse());
  }
}
