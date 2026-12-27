package irvine.oeis.a396;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A396198 a(n) = Sum_{k=0..n} (-1)^k*A396200(n, k), even bisection only.
 * @author Gregory Morse
 */
public class A396198 extends AffineSubsequence {

  /** Construct the sequence. */
  public A396198() {
    super(0, new AlternatingRowSumSequence(0, new A396200(), n -> n + 1), 2, 0);
  }
}
