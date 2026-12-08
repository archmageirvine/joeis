package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112064 Positive integers n for which A112049(n) == 4.
 * @author Gregory Morse
 */
public class A112064 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112064() {
    super(1, 1, new A112049(), 4);
  }
}
