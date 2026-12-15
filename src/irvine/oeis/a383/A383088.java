package irvine.oeis.a383;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A383088
 * @author Gregory Morse
 */
public class A383088 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A383088() {
    super(false, p -> Arrays.stream(runSums(p)).distinct().count() != 1);
  }
}
