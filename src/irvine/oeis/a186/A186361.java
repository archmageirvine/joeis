package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186361 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k cycles that are not up-down. A cycle (b(1), b(2), ...) is said to be up-down if, when written with its smallest element in the first position, it satisfies b(1)&lt;b(2)&gt;b(3)&lt;... .
 * @author Gregory Morse
 */
public class A186361 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186361() {
    this(DirectSequence.create(new A000111()));
  }

  private A186361(final DirectSequence up) {
    super(0, n -> n / 3, n -> Functions.FACTORIAL.z(n - 1).subtract(up.a(n - 1)));
  }
}
