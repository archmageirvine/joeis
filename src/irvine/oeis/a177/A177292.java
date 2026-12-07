package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177292 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177292 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177292() {
    super(3, 2);
  }
}
