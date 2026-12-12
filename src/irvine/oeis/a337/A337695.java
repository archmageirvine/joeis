package irvine.oeis.a337;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A337695
 * @author Gregory Morse
 */
public class A337695 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A337695() {
    super(1, p -> p.length > 0 && !CompositionParts.coprimeDistinct(p, true));
  }
}
