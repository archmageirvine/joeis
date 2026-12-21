package irvine.oeis.a356;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A356066 Numbers with a prime index that is not a prime-power. Complement of A355743.
 * @author Gregory Morse
 */
public class A356066 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A356066() {
    super(false, p -> Arrays.stream(p).anyMatch(k -> Functions.OMEGA.i(k) != 1));
  }
}
