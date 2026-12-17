package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a024.A024785;

/**
 * A052023 Every suffix of palindromic prime a(n), containing no '0' digit, is prime (left-truncatable palindromic primes).
 * @author Georg Fischer, Gregory Morse
 */
public class A052023 extends FiniteSequence {

  /** Construct the sequence. */
  public A052023() {
    super(1, FINITE, new Z[0]);
    final A024785 seq = new A024785();
    for (Z k; (k = seq.next()) != null; ) {
      if (Functions.REVERSE.z(k).equals(k)) {
        add(k);
      }
    }
  }
}
