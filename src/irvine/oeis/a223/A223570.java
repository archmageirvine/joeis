package irvine.oeis.a223;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.UnimodalAntidiagonals;

/**
 * A223570 Number of n X n 0..2 arrays with antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223570 extends LambdaSequence {

  /** Construct the sequence. */
  public A223570() {
    super(1, n -> UnimodalAntidiagonals.count(n, n, 2));
  }
}
