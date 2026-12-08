package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177295 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 5 in absolute value.
 * @author Gregory Morse
 */
public class A177295 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177295() {
    super(3, 5);
  }
}
