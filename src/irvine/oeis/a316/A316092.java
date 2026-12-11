package irvine.oeis.a316;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006450;
import irvine.oeis.a056.A056239;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A316092 Heinz numbers of integer partitions of prime numbers into prime parts.
 * @author Gregory Morse
 */
public class A316092 extends FilterSequence {

  /** Construct the sequence. */
  public A316092() {
    super(1, new MultiplicativeClosureSequence(1, new A006450()), n -> new A056239().a(n).isProbablePrime());
  }
}
