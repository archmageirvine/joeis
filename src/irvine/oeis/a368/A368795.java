package irvine.oeis.a368;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A368795 Lexicographically earliest sequence of nonnegative integers such that the doubly-infinite symmetric sequence b defined by b(n) = b(-n) = a(n) for any n &gt;= 0 has no three equidistant terms in arithmetic progression.
 * @author Gregory Morse
 */
public class A368795 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A368795() {
    super(0, 0, 3, Order.SYMMETRIC, false);
  }
}
