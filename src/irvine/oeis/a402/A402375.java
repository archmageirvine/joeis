package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a003.A003714;
import irvine.oeis.a022.A022290;

/**
 * A402375 Zeckendorf emirps: primes p such that the reversal of the Zeckendorf representation of p, A349238(p), is a prime different from p.
 * @author Sean A. Irvine
 */
public class A402375 extends FilterSequence {

  private static final DirectSequence A022290 = new A022290();
  private static final DirectSequence SEQ = DirectSequence.create(new A003714());

  /** Construct the sequence. */
  public A402375() {
    super(1, new A000040(), p -> {
      final Z t = A022290.a(Functions.REVERSE.z(2, SEQ.a(p)));
      return !t.equals(p) && t.isProbablePrime();
    });
  }
}
