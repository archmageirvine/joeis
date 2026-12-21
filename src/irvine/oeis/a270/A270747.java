package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270747 (r,1)-greedy sequence, where r(k) = 4/Pi^k.
 * @author Gregory Morse
 */
public class A270747 extends A270746 {

  /** Construct the sequence. */
  public A270747() {
    super(n -> CR.FOUR.divide(CR.PI.pow(n)));
  }
}
