package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177310 Number of permutations of 8 copies of 1..n with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177310 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177310() {
    super(8, 1);
  }
}
