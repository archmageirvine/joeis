package irvine.oeis.a399;

import irvine.oeis.a392.A392468;

/**
 * A399235 G.f. A(x) satisfies: A(x) = 1 + x * A(x/(1 - 2*x)^2) / (1 - x)^2.
 * @author Gregory Morse
 */
public class A399235 extends A392468 {

  /** Construct the sequence. */
  public A399235() {
    super(1, 2);
  }
}
