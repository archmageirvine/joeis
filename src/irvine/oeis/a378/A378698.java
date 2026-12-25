package irvine.oeis.a378;

import irvine.oeis.a116.A116470;
import irvine.oeis.partition.IncreasingPartCompositions;

/**
 * A378698 Number of compositions of n into parts whose sizes are Fibonacci or Lucas numbers.
 * @author Gregory Morse
 */
public class A378698 extends IncreasingPartCompositions {
  /** Construct the sequence. */
  public A378698() {
    super(new A116470().skip());
  }
}
