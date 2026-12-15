package irvine.oeis.a164;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a002.A002385;

/**
 * A164374
 * @author Gregory Morse
 */
public class A164374 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A164374() {
    super(1, new A002385(), 2);
  }
}
