package irvine.oeis.a332;

import irvine.math.cr.CR;

/**
 * A332521 Decimal expansion of the number u such that the line normal to the graph of y = sin x at (u, sin u) passes through (2,0).
 * @author Gregory Morse
 */
public class A332521 extends A332501 {

  /** Construct the sequence. */
  public A332521() {
    super(1, CR.TWO);
  }
}
