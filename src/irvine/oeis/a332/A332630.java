package irvine.oeis.a332;

import irvine.math.cr.CR;

/**
 * A332630 Decimal expansion of arclength between (0,1) and (1,2) on y = 2^x.
 * @author Gregory Morse
 */
public class A332630 extends A332629 {

  /** Construct the sequence. */
  public A332630() {
    super(CR.LOG2);
  }
}
