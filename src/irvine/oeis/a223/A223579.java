package irvine.oeis.a223;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.UnimodalAntidiagonals;

/**
 * A223579 Number of n X n 0..3 arrays with antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223579 extends LambdaSequence {

  /** Construct the sequence. */
  public A223579() {
    super(1, n -> UnimodalAntidiagonals.count(n, n, 3));
  }
}
