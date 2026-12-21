package irvine.oeis.a322;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A322286 Lexicographically earliest sequence of positive integers without 4 terms in a weakly increasing arithmetic progression.
 * @author Gregory Morse
 */
public class A322286 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A322286() {
    super(1, 1, 4, Order.RISING, false);
  }
}
