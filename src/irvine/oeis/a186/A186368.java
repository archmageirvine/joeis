package irvine.oeis.a186;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186368 Triangle read by rows: T(n,k) is the number of cycle-up-down permutations of {1,2,...,n} having k excedances (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A186368 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186368() {
    this(DirectSequence.create(new A000111()));
  }

  private A186368(final DirectSequence up) {
    super(0, 1, n -> n / 2, n -> n / 2,
      n -> up.a(n - 1), n -> up.a(n - 1));
  }
}
