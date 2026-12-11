package irvine.oeis.a316;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006450;
import irvine.oeis.a056.A056239;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;

/**
 * A316151 Heinz numbers of strict integer partitions of prime numbers into prime parts.
 * @author Gregory Morse
 */
public class A316151 extends FilterSequence {

  /** Construct the sequence. */
  public A316151() {
    super(1, new DistinctMultiplicativeClosureSequence(new A006450()), n -> new A056239().a(n).isProbablePrime());
  }
}
