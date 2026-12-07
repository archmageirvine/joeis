package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177305 Number of permutations of 6 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177305 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177305() {
    super(6, 2);
  }
}
