package irvine.oeis.a354;

import irvine.oeis.FilterPositionSequence;

/**
 * A354767 Indices of terms in A354169 that have Hamming weight 1.
 * @author Gregory Morse
 */
public class A354767 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354767() {
    super(1, 0, new A354169(), k -> k.bitCount() == 1);
  }
}
