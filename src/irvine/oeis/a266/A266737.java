package irvine.oeis.a266;

import irvine.oeis.MultisetMonotonePattern;

/**
 * A266737 Number of words on {1,1,1,2,2,2,3,3,3,4,4,4,...,n,n,n} avoiding the pattern 1234.
 * @author Gregory Morse
 */
public class A266737 extends MultisetMonotonePattern {

  /** Construct the sequence. */
  public A266737() {
    super(3, 4);
  }
}
