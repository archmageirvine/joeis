package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.StructuredThinningTrees;
import irvine.oeis.StructuredThinningTrees.Structure;

/**
 * A124345 Number of mobiles (circular rooted trees) on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124345 extends LambdaSequence {

  /** Construct the sequence. */
  public A124345() {
    super(1, new StructuredThinningTrees(Structure.MOBILE)::count);
  }
}
