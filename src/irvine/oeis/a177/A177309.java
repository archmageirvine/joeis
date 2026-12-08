package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177309 Number of permutations of 7 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177309 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177309() {
    super(7, 3);
  }
}
