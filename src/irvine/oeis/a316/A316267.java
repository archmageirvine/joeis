package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316267 FDH numbers of strict integer partitions of prime numbers with a prime number of prime parts.
 * @author Gregory Morse
 */
public class A316267 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316267() {
    super(p -> Predicates.PRIME.is(p.length) && Predicates.PRIME.is(Functions.SUM.z(p)) && Arrays.stream(p).allMatch(Predicates.PRIME::is));
  }
}
