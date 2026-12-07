package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177308 Number of permutations of 7 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177308 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177308() {
    super(7, 2);
  }
}
