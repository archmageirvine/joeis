package irvine.oeis.a332;

import irvine.math.cr.CR;

/**
 * A332631 Decimal expansion of arclength between (0,1) and (1,1/e) on y = 1/e^x.
 * @author Gregory Morse
 */
public class A332631 extends A332629 {

  /** Construct the sequence. */
  public A332631() {
    super(CR.ONE.negate());
  }
}
