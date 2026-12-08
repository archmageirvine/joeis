package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.LudicSieve;
import irvine.oeis.a000.A000027;

/**
 * A276347 Numbers n for which A020639(n) = A272565(n).
 * @author Gregory Morse
 */
public class A276347 extends FilterSequence {

  /** Construct the sequence. */
  public A276347() {
    this(new LudicSieve());
  }

  private A276347(final LudicSieve sieve) {
    super(1, new A000027(), n -> sieve.first(n).compareTo(Functions.LPF.z(n)) == 0);
  }
}
