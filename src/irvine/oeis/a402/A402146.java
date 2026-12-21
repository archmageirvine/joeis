package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A402146 Number of 1-based restricted growth (ORG) permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A402146 extends HeinzWords {

  /** Construct the sequence. */
  public A402146() {
    super(p -> (p.length == 0 || CompositionParts.distinct(p) == p[0]) ? restrictedGrowth(CompositionParts.reverse(CompositionParts.runLengths(p))) : Z.ZERO);
  }
}
