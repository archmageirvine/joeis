package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177304 Number of permutations of 6 copies of 1..n with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177304 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177304() {
    super(6, 1);
  }
}
