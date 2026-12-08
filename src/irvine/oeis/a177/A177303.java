package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177303 Number of permutations of 5 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177303 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177303() {
    super(5, 3);
  }
}
