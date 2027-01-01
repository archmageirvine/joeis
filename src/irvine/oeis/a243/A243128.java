package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A243128 Squarefree numbers k such that 4k &lt;= sum of squarefree divisors of 4k.
 * @author Gregory Morse
 */
public class A243128 extends FilterSequence {

  /** Construct the sequence. */
  public A243128() {
    super(1, new A005117(), n -> Functions.SIGMA.z(n).multiply(n.isOdd() ? 3 : 1).compareTo(n.multiply(4)) >= 0);
  }
}
