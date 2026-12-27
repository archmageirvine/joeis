package irvine.oeis.a395;

import irvine.oeis.FilterPositionSequence;

/**
 * A395044 Numbers k such that the greatest prime dividing arithmetic derivative of k is larger than the greatest prime dividing k.
 * @author Gregory Morse
 */
public class A395044 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A395044() {
    super(1, new A395043(), 1);
  }
}
