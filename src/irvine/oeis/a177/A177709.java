package irvine.oeis.a177;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a002.A002110;

/**
 * A177709 Sums of 4 distinct primorials.
 * @author Gregory Morse
 */
public class A177709 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A177709() {
    super(1, new A002110(), 4);
  }
}
