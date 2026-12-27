package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080265 A014486-index of the stunted binomial-mod-2 zigzag trees. See A080263.
 * @author Gregory Morse
 */
public class A080265 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080265() {
    super(0, new A080263(), CatalanTreeRanks::rank);
  }
}
