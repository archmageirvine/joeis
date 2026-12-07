package irvine.oeis.a354;

import irvine.oeis.FilterPositionSequence;

/**
 * A354798 Indices of terms in A354169 that are not powers of 2.
 * @author Gregory Morse
 */
public class A354798 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354798() {
    super(1, 0, new A354169(), k -> k.bitCount() != 1);
  }
}
