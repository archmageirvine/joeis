package irvine.oeis.a304;

import irvine.oeis.a054.A054429;
import irvine.oeis.transform.SubmaskWalk;

/**
 * A304083 Permutation of nonnegative integers: Minimal subset/superset bitmask transform of A054429.
 * @author Gregory Morse
 */
public class A304083 extends SubmaskWalk {

  /** Construct the sequence. */
  public A304083() {
    super(new A054429(), false);
  }
}
