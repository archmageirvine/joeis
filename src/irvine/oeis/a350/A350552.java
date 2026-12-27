package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A350552 Numbers k for which A000120(k) = A000120(k'), where k' is arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A350552 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A350552() {
    super(1, 0, n -> Long.bitCount(n) == Functions.ARD.z(n).bitCount());
  }
}
