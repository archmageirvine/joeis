package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.oeis.DivisorCompositions;

/**
 * A286851 Number of compositions (ordered partitions) of n into unitary divisors of n.
 * @author Gregory Morse
 */
public class A286851 extends DivisorCompositions {

  /** Construct the sequence. */
  public A286851() {
    super((n, d) -> Functions.GCD.i(d, n / d) == 1, false);
  }
}
