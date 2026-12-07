package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177288 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 7 in absolute value.
 * @author Gregory Morse
 */
public class A177288 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177288() {
    super(2, 7);
  }
}
