package irvine.oeis.a320;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A320323 Numbers whose product of prime indices (A003963) is a perfect power and where each prime index has the same number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A320323 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A320323() {
    super(false, p -> Z.valueOf(product(p)).isPower() != null && Arrays.stream(p).map(k -> Functions.BIG_OMEGA.i(k)).distinct().count() == 1);
  }
}
