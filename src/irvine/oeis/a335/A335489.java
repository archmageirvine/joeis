package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A335489 Number of strict permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335489 extends HeinzWords {

  /** Construct the sequence. */
  public A335489() {
    super(p -> CompositionParts.allDistinct(p) ? Functions.FACTORIAL.z(p.length) : Z.ZERO);
  }
}
