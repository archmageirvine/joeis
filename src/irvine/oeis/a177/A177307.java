package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177307 Number of permutations of 7 copies of 1..n with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177307 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177307() {
    super(7, 1);
  }
}
