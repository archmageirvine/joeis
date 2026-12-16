package irvine.oeis.a343;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a016.A016754;

/**
 * A343099 Sums of 3 distinct odd squares.
 * @author Gregory Morse
 */
public class A343099 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A343099() {
    super(1, new A016754(), 3);
  }
}
