package irvine.oeis.a329;

import irvine.oeis.FilterPositionSequence;

/**
 * A329357 Numbers whose reversed binary expansion has co-Lyndon factorization of length 2.
 * @author Gregory Morse
 */
public class A329357 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A329357() {
    super(1, 1, new A329326(), 2);
  }
}
