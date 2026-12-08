package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177284 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177284 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177284() {
    super(2, 3);
  }
}
