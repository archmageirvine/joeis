package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.StructuredThinningTrees;
import irvine.oeis.StructuredThinningTrees.Structure;

/**
 * A124347 Number of labeled rooted trees on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124347 extends LambdaSequence {

  /** Construct the sequence. */
  public A124347() {
    super(1, new StructuredThinningTrees(Structure.LABELLED)::count);
  }
}
