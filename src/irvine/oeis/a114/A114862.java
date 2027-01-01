package irvine.oeis.a114;

import irvine.oeis.InverseSequence;

/**
 * A114862 Inverse permutation to sequence A114861.
 * @author Gregory Morse
 */
public class A114862 extends InverseSequence {

  /** Construct the sequence. */
  public A114862() {
    super(1, 1, new A114861());
  }
}
