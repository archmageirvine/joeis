package irvine.oeis.a229;

import irvine.oeis.recur.EquidistantProgressionAvoidance;

/**
 * A229037 The "forest fire": sequence of positive integers where each is chosen to be as small as possible subject to the condition that no three terms a(j), a(j+k), a(j+2k) (for any j and k) form an arithmetic progression.
 * @author Gregory Morse
 */
public class A229037 extends EquidistantProgressionAvoidance {

  /** Construct the sequence. */
  public A229037() {
    super(1, 1, 3, Order.ORDERED, false);
  }
}
