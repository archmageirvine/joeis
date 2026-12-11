package irvine.oeis.a385;

import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a268.A268335;

/**
 * A385416 The number of unordered factorizations of n into exponentially odd numbers (A268335).
 * @author Gregory Morse
 */
public class A385416 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A385416() {
    super(new A268335()::is, false);
  }
}
