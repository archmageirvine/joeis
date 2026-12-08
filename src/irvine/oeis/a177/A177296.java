package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177296 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 6 in absolute value.
 * @author Gregory Morse
 */
public class A177296 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177296() {
    super(3, 6);
  }
}
