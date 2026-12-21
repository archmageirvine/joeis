package irvine.oeis.a403;

import irvine.oeis.gf.EgfSequence;

/**
 * A403181 Number of partitions of [n] into alternating lists of odd length.
 * @author Gregory Morse
 */
public class A403181 extends EgfSequence {

  /** Construct the sequence. */
  public A403181() {
    super(0, "exp(2*tan(x)-x)");
  }
}
