package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.StructuredThinningTrees;
import irvine.oeis.StructuredThinningTrees.Structure;

/**
 * A124348 Number of increasing rooted trees on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124348 extends LambdaSequence {

  /** Construct the sequence. */
  public A124348() {
    super(1, new StructuredThinningTrees(Structure.INCREASING)::count);
  }
}
