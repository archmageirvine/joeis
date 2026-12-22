package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a025.A025453;

/**
 * A379399 Numbers that can be written in exactly four different ways as a sum of at most nine positive third powers.
 * @author Gregory Morse
 */
public class A379399 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379399() {
    super(1, 0, new A025453(), 4);
  }
}
