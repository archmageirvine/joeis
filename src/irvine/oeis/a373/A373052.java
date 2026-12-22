package irvine.oeis.a373;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A373052 Lexicographically earliest sequence of positive integers such that no three terms a(j), a(j+k), a(j+2k) (for any j and k) form a weakly decreasing arithmetic progression.
 * @author Gregory Morse
 */
public class A373052 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A373052() {
    super(1, 1, 3, Order.FALLING, false);
  }
}
