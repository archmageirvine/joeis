package irvine.oeis.a332;

import irvine.math.cr.CR;

/**
 * A332522 Decimal expansion of the number u such that the line normal to the graph of y = sin x at (u, sin u) passes through (Pi/4,0).
 * @author Gregory Morse
 */
public class A332522 extends A332501 {

  /** Construct the sequence. */
  public A332522() {
    super(0, CR.PI.divide(4));
  }
}
