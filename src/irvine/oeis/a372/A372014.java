package irvine.oeis.a372;

import irvine.oeis.base.MotzkinLevelVisitTriangle;

/**
 * A372014 T(n,k) is the total number of levels in all Motzkin paths of length n containing exactly k path nodes; triangle T(n,k), n&gt;=0, 1&lt;=k&lt;=n+1, read by rows.
 * @author Gregory Morse
 */
public class A372014 extends MotzkinLevelVisitTriangle {

  /** Construct the sequence. */
  public A372014() {
    super(true);
  }
}
