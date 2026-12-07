package irvine.oeis.a160;

import irvine.oeis.InverseSequence;
import irvine.oeis.a075.A075075;

/**
 * A160516 Inverse permutation to A075075.
 * @author Gregory Morse
 */
public class A160516 extends InverseSequence {

  /** Construct the sequence. */
  public A160516() {
    super(1, 1, new A075075());
  }
}
