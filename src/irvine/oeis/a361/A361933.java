package irvine.oeis.a361;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A361933 Lexicographically earliest sequence of positive integers such that no three terms a(j), a(j+k), a(j+2k) (for any j and k) form an arithmetic progression in any order.
 * @author Gregory Morse
 */
public class A361933 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A361933() {
    super(1, 1, 3, Order.ANY_ORDER, false);
  }
}
