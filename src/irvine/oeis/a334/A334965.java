package irvine.oeis.a334;

import java.util.stream.IntStream;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A334965 Numbers with strictly increasing prime multiplicities.
 * @author Gregory Morse
 */
public class A334965 extends FilterSequence {

  /** Construct the sequence. */
  public A334965() {
    super(1, new A000027(), k -> {
      final FactorSequence fs = Jaguar.factor(k);
      final Z[] primes = fs.toZArray();
      return IntStream.range(1, primes.length).allMatch(j -> fs.getExponent(primes[j - 1]) < fs.getExponent(primes[j]));
    });
  }
}
