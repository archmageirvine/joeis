package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A344585 Numbers whose sum of proper divisors (A001065) is greater than their arithmetic derivative (A003415).
 * @author Gregory Morse
 */
public class A344585 extends FilterSequence {

  /** Construct the sequence. */
  public A344585() {
    super(1, new A000027(), n -> Functions.ALIQUOT.z(n).compareTo(Functions.ARD.z(n)) > 0);
  }
}
