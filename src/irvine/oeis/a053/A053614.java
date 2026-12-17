package irvine.oeis.a053;

import irvine.oeis.a000.A000217;
import irvine.oeis.a001.A001422;

/**
 * A053614 Numbers that are not the sum of distinct triangular numbers.
 * @author Georg Fischer
 */
public class A053614 extends A001422 {

  /** Construct the sequence. */
  public A053614() {
    super(new A000217().skip());
  }
}
