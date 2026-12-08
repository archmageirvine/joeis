package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177287 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 6 in absolute value.
 * @author Gregory Morse
 */
public class A177287 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177287() {
    super(2, 6);
  }
}
