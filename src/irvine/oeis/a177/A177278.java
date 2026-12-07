package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177278 Number of permutations of 1..n with all adjacent differences &lt;= 6 in absolute value.
 * @author Gregory Morse
 */
public class A177278 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177278() {
    super(1, 6);
  }
}
