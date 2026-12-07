package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177300 Number of permutations of 4 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177300 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177300() {
    super(4, 3);
  }
}
