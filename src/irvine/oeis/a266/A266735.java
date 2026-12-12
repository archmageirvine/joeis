package irvine.oeis.a266;

import irvine.oeis.MultisetMonotonePattern;

/**
 * A266735 Number of words on {1,1,2,2,3,3,...,n,n} avoiding the pattern 12345.
 * @author Gregory Morse
 */
public class A266735 extends MultisetMonotonePattern {

  /** Construct the sequence. */
  public A266735() {
    super(2, 5);
  }
}
