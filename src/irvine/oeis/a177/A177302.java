package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177302 Number of permutations of 5 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177302 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177302() {
    super(5, 2);
  }
}
