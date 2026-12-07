package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177293 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177293 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177293() {
    super(3, 3);
  }
}
