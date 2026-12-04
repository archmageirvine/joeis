package irvine.oeis.a265;

import irvine.oeis.FilterPositionSequence;

/**
 * A265897 Numbers n for which (2n+1)! / n! [= A000407(n)] is &gt;= k! but &lt; 2*k! for some k; positions of ones in A265891.
 * in A265891.
 * @author Gregory Morse
 */
public class A265897 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A265897() {
    super(0, 0, new A265891(), 1);
  }
}
