package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270751 (r,1)-greedy sequence, where r(k) = 1/(k*phi) and phi = golden ratio.
 * @author Gregory Morse
 */
public class A270751 extends A270746 {

  /** Construct the sequence. */
  public A270751() {
    super(n -> CR.PHI.multiply(n).inverse());
  }
}
