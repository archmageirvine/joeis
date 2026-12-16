package irvine.oeis.a389;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A389812 Numbers whose prime indices are not in arithmetic progression.
 * @author Gregory Morse
 */
public class A389812 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A389812() {
    super(false, p -> Arrays.stream(differences(p, false)).distinct().count() > 1);
  }
}
