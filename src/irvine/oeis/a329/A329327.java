package irvine.oeis.a329;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a211.A211100;

/**
 * A329327 Numbers whose binary expansion has Lyndon factorization of length 2 (the minimum for n &gt; 1).
 * @author Gregory Morse
 */
public class A329327 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A329327() {
    super(1, 0, new A211100(), 2);
  }
}
