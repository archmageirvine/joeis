package irvine.oeis.a177;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a002.A002110;

/**
 * A177697 Sums of 3 distinct primorials.
 * @author Gregory Morse
 */
public class A177697 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A177697() {
    super(1, new A002110(), 3);
  }
}
