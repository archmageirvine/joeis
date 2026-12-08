package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177289 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 8 in absolute value.
 * @author Gregory Morse
 */
public class A177289 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177289() {
    super(2, 8);
  }
}
