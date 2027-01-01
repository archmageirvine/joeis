package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;

/**
 * A348004 Numbers whose unitary divisors have distinct values of the unitary totient function uphi (A047994).
 * @author Gregory Morse
 */
public class A348004 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A348004() {
    super(1, 1, new A348001(), (n, v) -> v.equals(Functions.USIGMA0.z(n)));
  }
}
