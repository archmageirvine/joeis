package irvine.oeis.a233;

import irvine.oeis.a179.A179016;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A233270 a(n) = A233271(n) - A179016(n).
 * @author Gregory Morse
 */
public class A233270 extends PairTransformSequence {

  /** Construct the sequence. */
  public A233270() {
    super(0, new A233271(), new A179016(), (n, u, v) -> u.subtract(v));
  }
}
