package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270916 (r,1)-greedy sequence, where r(k) = 1/(k*sqrt(2)).
 * @author Gregory Morse
 */
public class A270916 extends A270746 {

  /** Construct the sequence. */
  public A270916() {
    super(n -> CR.SQRT2.multiply(n).inverse());
  }
}
