package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177299 Number of permutations of 4 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177299 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177299() {
    super(4, 2);
  }
}
