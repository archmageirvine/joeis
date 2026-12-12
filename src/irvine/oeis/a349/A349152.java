package irvine.oeis.a349;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A349152
 * @author Gregory Morse
 */
public class A349152 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A349152() {
    super(1, p -> CompositionParts.partsDivideSum(p));
  }
}
