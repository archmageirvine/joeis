package irvine.oeis.a253;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a247.A247666;

/**
 * A253767 Partial sums of A247666.
 * @author Gregory Morse
 */
public class A253767 extends PartialSumSequence {

  /** Construct the sequence. */
  public A253767() {
    super(0, new A247666());
  }
}
