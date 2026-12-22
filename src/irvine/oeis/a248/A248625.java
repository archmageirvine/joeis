package irvine.oeis.a248;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A248625 Lexicographically earliest sequence of nonnegative integers such that no triple (a(n),a(n+d),a(n+2d)) is in arithmetic progression, for any d&gt;0, n&gt;=0.
 * @author Gregory Morse
 */
public class A248625 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A248625() {
    super(0, 0, 3, Order.ORDERED, false);
  }
}
