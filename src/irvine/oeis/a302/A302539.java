package irvine.oeis.a302;

import java.util.Arrays;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A302539 Squarefree numbers whose prime indices other than 1 are prime numbers.
 * @author Gregory Morse
 */
public class A302539 extends FilterSequence {
  /** Construct the sequence. */
  public A302539() {
    super(1, new A000027(), k -> SQUAREFREE.test(k) && Arrays.stream(PrimeIndexProfiles.parts(k)).allMatch(p -> p.isOne() || p.isPrime()));
  }
}
