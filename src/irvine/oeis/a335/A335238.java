package irvine.oeis.a335;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A335238
 * @author Gregory Morse
 */
public class A335238 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335238() {
    super(1, p -> !CompositionParts.coprimeDistinct(p, false));
  }
}
