package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.LudicSieve;
import irvine.oeis.a000.A000027;

/**
 * A276437 Numbers n for which A020639(n) &lt;&gt; A272565(n).
 * @author Gregory Morse
 */
public class A276437 extends FilterSequence {

  /** Construct the sequence. */
  public A276437() {
    this(new LudicSieve());
  }

  private A276437(final LudicSieve sieve) {
    super(1, new A000027(), n -> sieve.first(n).compareTo(Functions.LPF.z(n)) != 0);
  }
}
