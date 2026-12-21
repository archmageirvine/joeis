package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270750 (r,1)-greedy sequence, where r(k) = 1/(k*log(k+1)).
 * @author Gregory Morse
 */
public class A270750 extends A270746 {

  /** Construct the sequence. */
  public A270750() {
    super(n -> CR.valueOf(n + 1).log().multiply(n).inverse());
  }
}
