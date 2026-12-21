package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.a006.A006881;
import irvine.oeis.closure.DistinctAdditiveClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371453 Numbers whose binary indices are all squarefree semiprimes.
 * @author Gregory Morse
 */
public class A371453 extends DistinctAdditiveClosureSequence {

  /** Construct the sequence. */
  public A371453() {
    super(1, new SimpleTransformSequence(1, new A006881(), k -> Z.ONE.shiftLeft(k.intValueExact() - 1)));
    super.next(); // Omit the empty subset.
  }
}
