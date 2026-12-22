package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A239227 Primes p of the form 4k + 3 such that A000120(p) &gt;= A000120(3p).
 * @author Gregory Morse
 */
public class A239227 extends FilterSequence {

  /** Construct the sequence. */
  public A239227() {
    super(1, new A000040(), n ->
      n.mod(Z.valueOf(4)).equals(Z.valueOf(3)) && (Functions.DIGIT_SUM.z(2, n)
        .compareTo(Functions.DIGIT_SUM.z(2, n.multiply(3))) >= 0));
  }
}
