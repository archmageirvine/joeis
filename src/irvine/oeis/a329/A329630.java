package irvine.oeis.a329;

import java.util.Arrays;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A329630 Products of distinct primes of nonprime squarefree index.
 * @author Gregory Morse
 */
public class A329630 extends FilterSequence {
  /** Construct the sequence. */
  public A329630() {
    super(1, new A000027(), k -> SQUAREFREE.test(k) && Arrays.stream(PrimeIndexProfiles.parts(k)).allMatch(p -> !p.isPrime() && SQUAREFREE.test(p)));
  }
}
