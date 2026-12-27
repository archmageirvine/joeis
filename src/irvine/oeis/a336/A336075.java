package irvine.oeis.a336;

import irvine.math.cr.CR;

/**
 * A336075 Decimal expansion of the ratio of segment areas for arclength Pi/5 on the unit circle; see Comments.
 * @author Gregory Morse
 */
public class A336075 extends A336074 {

  /** Construct the sequence. */
  public A336075() {
    super(3, CR.PI.divide(5));
  }
}
