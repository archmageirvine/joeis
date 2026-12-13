package irvine.oeis.a344;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A344619 The a(n)-th composition in standard order (A066099) has alternating sum 0.
 * @author Gregory Morse
 */
public class A344619 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A344619() {
    super(1, p -> CompositionParts.signedSum(p, 5, false) == 0);
  }
}
