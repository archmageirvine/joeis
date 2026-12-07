package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177283 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177283 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177283() {
    super(2, 2);
  }
}
