package irvine.oeis.a395;

import irvine.oeis.FilterPositionSequence;

/**
 * A395045 Numbers k such that the greatest prime dividing arithmetic derivative of k is not larger than the greatest prime dividing k.
 * @author Gregory Morse
 */
public class A395045 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A395045() {
    super(1, 2, new A395043().skip(1), 0);
  }
}
