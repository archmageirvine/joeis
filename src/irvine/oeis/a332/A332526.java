package irvine.oeis.a332;

import irvine.math.cr.CR;

/**
 * A332526 Decimal expansion of the minimal distance between distinct branches of the tangent function; see Comments.
 * @author Gregory Morse
 */
public class A332526 extends A332525 {

  /** Construct the sequence. */
  public A332526() {
    super(CR.PI.divide(2), 2);
  }
}
