package irvine.oeis.a186;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186358 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k up-down cycles (0&lt;=k&lt;=n). A cycle (b(1), b(2), ...) is said to be up-down if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&gt;b(3)&lt;... .
 * @author Gregory Morse
 */
public class A186358 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186358() {
    this(DirectSequence.create(new A000111()));
  }

  private A186358(final DirectSequence up) {
    super(0, n -> n, n -> up.a(n - 1));
  }
}
