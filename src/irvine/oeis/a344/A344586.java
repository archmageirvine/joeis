package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A344586 Numbers k for which A003415(k) &gt;= A001065(k), where A003415 gives the arithmetic derivative, and A001065 is the sum of proper divisors.
 * @author Gregory Morse
 */
public class A344586 extends FilterSequence {

  /** Construct the sequence. */
  public A344586() {
    super(1, new A000027(), n -> Functions.ALIQUOT.z(n).compareTo(Functions.ARD.z(n)) <= 0);
  }
}
