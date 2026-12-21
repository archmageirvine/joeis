package irvine.oeis.a356;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A356064 Numbers with a prime index other than 1 that is not a prime-power. Complement of A302492.
 * @author Gregory Morse
 */
public class A356064 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A356064() {
    super(false, p -> Arrays.stream(p).anyMatch(k -> Functions.OMEGA.i(k) > 1));
  }
}
