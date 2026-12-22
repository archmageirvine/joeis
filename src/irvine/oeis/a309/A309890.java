package irvine.oeis.a309;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A309890 Lexicographically earliest sequence of positive integers without triples in weakly increasing arithmetic progression.
 * @author Gregory Morse
 */
public class A309890 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A309890() {
    super(1, 1, 3, Order.RISING, false);
  }
}
