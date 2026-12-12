package irvine.oeis.a266;

import irvine.oeis.MultisetMonotonePattern;

/**
 * A266741 Number of words on {1,1,1,1,2,2,2,2,3,3,3,3,4,4,4,4,...,n,n,n,n} avoiding the pattern 12345.
 * @author Gregory Morse
 */
public class A266741 extends MultisetMonotonePattern {

  /** Construct the sequence. */
  public A266741() {
    super(4, 5);
  }
}
