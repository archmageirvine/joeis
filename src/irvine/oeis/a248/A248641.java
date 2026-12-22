package irvine.oeis.a248;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A248641 Lexicographically earliest positive sequence which does not contain a 4-term equidistant subsequence (a(n+k*d); k=0,1,2,3) in arithmetic progression.
 * @author Gregory Morse
 */
public class A248641 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A248641() {
    super(0, 1, 4, Order.ORDERED, false);
  }
}
