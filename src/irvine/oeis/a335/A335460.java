package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A335460 Number of (1,2,1) or (2,1,2)-matching permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335460 extends HeinzWords {

  /** Construct the sequence. */
  public A335460() {
    super(p -> words(CompositionParts.runLengths(p)).subtract(Functions.FACTORIAL.z(CompositionParts.distinct(p))));
  }
}
