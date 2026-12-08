package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177290 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 9 in absolute value.
 * @author Gregory Morse
 */
public class A177290 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177290() {
    super(2, 9);
  }
}
