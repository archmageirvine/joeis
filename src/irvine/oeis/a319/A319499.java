package irvine.oeis.a319;

import irvine.oeis.InverseSequence;

/**
 * A319499 Inverse permutation to A319268.
 * @author Gregory Morse
 */
public class A319499 extends InverseSequence {

  /** Construct the sequence. */
  public A319499() {
    super(1, 1, new A319268());
  }
}
