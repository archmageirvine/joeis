package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A327922 Odd numbers m &gt;= 3 for which phi(2*m)/2 = phi(m)/2 is even, where phi = A000010 (Euler's totient).
 * @author Gregory Morse
 */
public class A327922 extends FilterSequence {

  /** Construct the sequence. */
  public A327922() {
    super(1, new A005408(), n -> !n.isOne() && Functions.PHI.z(n).mod(4) == 0);
  }
}
