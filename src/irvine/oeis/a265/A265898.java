package irvine.oeis.a265;

import irvine.oeis.FilterPositionSequence;

/**
 * A265898 Numbers n for which (2n)! / n! [= A001813(n)] is &gt;= k! but &lt; 2*k! for some k; positions of ones in A265894.
 * A265894.
 * @author Gregory Morse
 */
public class A265898 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A265898() {
    super(0, 0, new A265894(), 1);
  }
}
