package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177286 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 5 in absolute value.
 * @author Gregory Morse
 */
public class A177286 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177286() {
    super(2, 5);
  }
}
