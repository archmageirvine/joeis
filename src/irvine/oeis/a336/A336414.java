package irvine.oeis.a336;

import irvine.oeis.a181.A181796;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A336414 Number of divisors of n! with distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336414 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A336414() {
    super(true, A181796::count);
  }
}
