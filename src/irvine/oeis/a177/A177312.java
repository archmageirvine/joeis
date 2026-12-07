package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177312 Number of permutations of 8 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177312 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177312() {
    super(8, 3);
  }
}
