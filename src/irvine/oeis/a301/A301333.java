package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.oeis.SelectedPartCompositions;

/**
 * A301333 Number of compositions (ordered partitions) of n into parts having the same number of prime divisors (counted with multiplicity) as n.
 * @author Gregory Morse
 */
public class A301333 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A301333() {
    super((n, k) -> Functions.BIG_OMEGA.i(n) == Functions.BIG_OMEGA.i(k));
  }
}
