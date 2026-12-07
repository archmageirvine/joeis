package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177294 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 4 in absolute value.
 * @author Gregory Morse
 */
public class A177294 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177294() {
    super(3, 4);
  }
}
