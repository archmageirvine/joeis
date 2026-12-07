package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177311 Number of permutations of 8 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177311 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177311() {
    super(8, 2);
  }
}
