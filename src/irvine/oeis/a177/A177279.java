package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177279 Number of permutations of 1..n with all adjacent differences &lt;= 7 in absolute value.
 * @author Gregory Morse
 */
public class A177279 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177279() {
    super(1, 7);
  }
}
