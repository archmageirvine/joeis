package irvine.oeis.a242;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A242921 Lexicographically least increasing sequence avoiding double 3-term arithmetic progressions.
 * @author Gregory Morse
 */
public class A242921 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A242921() {
    super(0, 0, 3, Order.ORDERED, true);
  }
}
