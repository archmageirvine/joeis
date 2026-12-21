package irvine.oeis.a382;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A382856 Numbers whose prime indices do not have a mode of 1.
 * @author Gregory Morse
 */
public class A382856 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A382856() {
    super(true, p -> p[p.length - 1] != 1 || Arrays.stream(runs(p)).max().getAsInt() > Arrays.stream(p).filter(k -> k == 1).count());
  }
}
