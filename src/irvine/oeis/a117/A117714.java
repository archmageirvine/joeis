package irvine.oeis.a117;

import irvine.oeis.Combiner;
import irvine.oeis.a034.A034962;
import irvine.oeis.a152.A152470;

/**
 * A117714 a(n) = (A034962(n) - A152470(n))/2.
 * @author Gregory Morse
 */
public class A117714 extends Combiner {

  /** Construct the sequence. */
  public A117714() {
    super(1, new A034962(), new A152470(), (u, v) -> u.subtract(v).divide(2));
  }
}
