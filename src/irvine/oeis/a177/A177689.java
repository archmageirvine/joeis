package irvine.oeis.a177;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a002.A002110;

/**
 * A177689 Sums of 2 distinct primorials.
 * @author Gregory Morse
 */
public class A177689 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A177689() {
    super(1, new A002110(), 2);
  }
}
